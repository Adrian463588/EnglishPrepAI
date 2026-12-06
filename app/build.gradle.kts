import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
    alias(libs.plugins.roborazzi)
}

val keystorePropsFile = rootProject.file("keystore.properties")
val keystoreProps = Properties().apply {
    if (keystorePropsFile.isFile) {
        keystorePropsFile.inputStream().use(::load)
    }
}

fun resolveReleaseConfig(
    props: Properties,
    propertyName: String,
    vararg envVarNames: String,
): String? =
    envVarNames.firstNotNullOfOrNull { name ->
        providers.environmentVariable(name).orNull?.takeIf { it.isNotBlank() }
            ?: providers.gradleProperty(name).orNull?.takeIf { it.isNotBlank() }
    }
        ?: providers.gradleProperty(propertyName).orNull?.takeIf { it.isNotBlank() }
        ?: props.getProperty(propertyName)?.takeIf { it.isNotBlank() }

fun loadReleaseSigningValues(props: Properties): Map<String, String> = mapOf(
    "storeFile" to (resolveReleaseConfig(props, "storeFile", "KEYSTORE_FILE", "ANDROID_KEYSTORE_PATH") ?: ""),
    "storePassword" to (resolveReleaseConfig(props, "storePassword", "KEYSTORE_PASSWORD", "ANDROID_KEYSTORE_PASSWORD") ?: ""),
    "keyAlias" to (resolveReleaseConfig(props, "keyAlias", "KEY_ALIAS", "ANDROID_KEY_ALIAS") ?: ""),
    "keyPassword" to (resolveReleaseConfig(props, "keyPassword", "KEY_PASSWORD", "ANDROID_KEY_PASSWORD") ?: ""),
).filterValues { it.isNotBlank() }

val expectedReleaseSha256: String = (
    resolveReleaseConfig(keystoreProps, "expectedReleaseSha256", "EXPECTED_RELEASE_SIGNING_SHA256")
        ?: ""
    ).replace("\"", "")

val releaseSigningValues = loadReleaseSigningValues(keystoreProps)
val isolatedQa = providers.gradleProperty("isolatedQa").map(String::toBoolean).orElse(false)

val nativeProject = rootProject.layout.projectDirectory.dir("native/exam-core")
val nativeLibraries = layout.buildDirectory.dir("generated/examNative/jniLibs")
val nativeTarget = layout.buildDirectory.dir("intermediates/examNative/cargo")
val sdk = androidComponents.sdkComponents.sdkDirectory
val buildExamNative = tasks.register<Exec>("buildExamNative") {
    inputs.files(nativeProject.file("Cargo.toml"), nativeProject.file("Cargo.lock"))
    inputs.dir(nativeProject.dir("src"))
    outputs.dir(nativeLibraries)
    workingDir(nativeProject)
    commandLine(
        "cargo", "ndk", "-t", "arm64-v8a", "-t", "x86_64", "-P", "26",
        "-o", nativeLibraries.get().asFile.absolutePath, "build", "--release", "--locked",
    )
    doFirst {
        environment("ANDROID_NDK_HOME", sdk.get().dir("ndk/28.0.13004108").asFile.absolutePath)
        environment("CARGO_TARGET_DIR", nativeTarget.get().asFile.absolutePath)
    }
}

tasks.matching { it.name == "preBuild" }.configureEach { dependsOn(buildExamNative) }

android {
    namespace = "com.englishprep.ai"
    compileSdk = 35
    ndkVersion = "28.0.13004108"

    defaultConfig {
        applicationId = "com.englishprep.ai"
        minSdk = 26
        targetSdk = 35
        versionCode = 6
        versionName = "1.5.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables.useSupportLibrary = true
        buildConfigField("String", "EXPECTED_RELEASE_SIGNING_SHA256", "\"$expectedReleaseSha256\"")
    }

    signingConfigs {
        val requiredKeys = listOf("storeFile", "storePassword", "keyAlias", "keyPassword")
        if (requiredKeys.all { it in releaseSigningValues }) {
            val resolvedFile = rootProject.file(releaseSigningValues.getValue("storeFile"))
            if (resolvedFile.isFile) {
                create("release") {
                    storeFile = resolvedFile
                    storePassword = releaseSigningValues.getValue("storePassword")
                    keyAlias = releaseSigningValues.getValue("keyAlias")
                    keyPassword = releaseSigningValues.getValue("keyPassword")
                    enableV2Signing = true
                    enableV3Signing = true
                }
            }
        }
    }

    buildTypes {
        debug {
            if (isolatedQa.get()) applicationIdSuffix = ".qa"
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false
            isJniDebuggable = false
            vcsInfo {
                include = false
            }
            signingConfig = signingConfigs.findByName("release")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    androidResources {
        noCompress += listOf("wav", "ogg", "onnx", "litertlm")
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            isReturnDefaultValues = true
        }
    }

    sourceSets.getByName("main").jniLibs.srcDir(nativeLibraries)
    sourceSets.getByName("androidTest").assets.srcDir("$projectDir/schemas")

    roborazzi {
        outputDir.set(file("src/test/snapshots"))
    }

    packaging {
        resources {
            excludes += listOf("/META-INF/{AL2.0,LGPL2.1}", "DebugProbesKt.bin")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
        freeCompilerArgs.add("-Xannotation-default-target=param-property")
    }
}

dependencies {
    implementation(project(":core:exam-contract"))
    implementation(project(":core:model"))
    implementation(project(":core:scoring"))
    implementation(project(":core:database"))
    implementation(project(":core:data"))
    implementation(project(":core:media"))
    implementation(project(":core:designsystem"))
    implementation(project(":feature:home"))
    implementation(project(":feature:exam"))
    implementation(project(":feature:review"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3.windowsize)
    implementation(libs.androidx.compose.material.icons)

    implementation(libs.androidx.navigation.compose)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)

    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.documentfile)
    implementation(libs.androidx.work.runtime.ktx)


    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.collections.immutable)


    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.androidx.room.testing)
    testImplementation(libs.robolectric)
    testImplementation(libs.roborazzi)
    testImplementation(libs.roborazzi.compose)
    testImplementation(libs.roborazzi.junit.rule)
    testImplementation(libs.turbine)
    testImplementation(libs.androidx.compose.ui.test.junit4)

    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.room.testing)

    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
