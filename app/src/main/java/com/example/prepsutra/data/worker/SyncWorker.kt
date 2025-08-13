package com.example.prepsutra.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.prepsutra.domain.repository.CategoryRepository
import com.example.prepsutra.domain.repository.QuestionRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val categoryRepository: CategoryRepository,
    private val questionRepository: QuestionRepository
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            // Sync categories
            categoryRepository.syncCategories()
            
            // Sync questions
            questionRepository.syncQuestions()
            
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
