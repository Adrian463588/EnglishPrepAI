pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "EnglishPrepAI"
include(":app")
include(":core:exam-contract", ":core:model", ":core:scoring", ":core:database", ":core:data", ":core:media", ":core:designsystem")
include(":feature:home", ":feature:exam", ":feature:review")
