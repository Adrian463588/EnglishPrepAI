package com.englishprep.ai.data.scoring

import androidx.annotation.Keep
import com.englishprep.ai.exam.SectionScoreRequest
import com.englishprep.ai.exam.SectionScoringPort
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject
import javax.inject.Singleton

@Keep
@Singleton
class NativeItpSectionScorer @Inject constructor() : SectionScoringPort {
    private val available by lazy {
        try {
            System.loadLibrary("englishprep_exam")
            true
        } catch (_: LinkageError) {
            false
        }
    }

    override fun estimate(request: SectionScoreRequest): Int? {
        if (!available) return null
        return try {
            estimateV1(1, request.rawCorrect, request.sectionSize, request.minScaled, request.maxScaled)
                .takeIf { it in request.minScaled..request.maxScaled }
        } catch (_: LinkageError) {
            null
        }
    }

    private external fun estimateV1(version: Int, raw: Int, size: Int, min: Int, max: Int): Int
}

@Module
@InstallIn(SingletonComponent::class)
abstract class NativeScoringModule {
    @Binds
    abstract fun bindSectionScorer(implementation: NativeItpSectionScorer): SectionScoringPort
}
