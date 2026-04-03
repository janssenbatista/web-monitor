package dev.janssenbatista.webmonitor.ui

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class PrintWorker(context: Context, workerParams: WorkerParameters) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val name = inputData.getString("name") ?: "Guys"
        Log.i("PrintWorker", "Hello, $name! =D")
        return Result.success()
    }
}