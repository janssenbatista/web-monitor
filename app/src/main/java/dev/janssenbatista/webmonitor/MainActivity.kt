package dev.janssenbatista.webmonitor

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkRequest
import androidx.work.workDataOf
import dev.janssenbatista.webmonitor.data.local.JobEntity
import dev.janssenbatista.webmonitor.data.remote.JobService
import dev.janssenbatista.webmonitor.ui.JobWorker
import dev.janssenbatista.webmonitor.ui.MainViewModel
import dev.janssenbatista.webmonitor.ui.components.JobCard
import dev.janssenbatista.webmonitor.ui.theme.WebMonitorTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject
import java.util.UUID
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WebMonitorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val viewModel = koinViewModel<MainViewModel>()
                    val userState = viewModel.usersState
                    val jobService: JobService = koinInject()
                    val scope = rememberCoroutineScope()
                    var isFetching = remember { mutableStateOf(false) }

                    var jobId: UUID? = null

                    Column(Modifier.padding(innerPadding)) {
//                        userState.value.forEach {
//                            Text(text = it)
//                        }
//
//                        Button(onClick = {
//                            jobId = scheduleJob(applicationContext)
//                        }) {
//                            Text(text = "Agendar tarefa")
//                        }
//
//                        Button(onClick = {
//                            jobId?.let { jobId ->
//                                cancelJob(jobId, applicationContext)
//                            }
//                        }) {
//                            Text(text = "Cancelar tarefa")
//                        }

                        Column(

                        ) {
                            JobCard(
                                modifier = Modifier,
                                JobEntity(
                                    id = 1,
                                    title = "Ecolar",
                                    url = "https://google.com",
                                    lastExecution = java.time.LocalDateTime.now(),
                                    jobId = UUID.randomUUID(),
                                    enabledJob = true,
                                ),
                                isFetching = isFetching.value,
                                onDeleteClick = {},
                                onVerifyNow = {
                                    scope.launch(Dispatchers.IO) {
                                        verifyService(jobService, "https://google.com", isFetching)
                                    }
                                    true
                                }
                            )
                            JobCard(
                                modifier = Modifier,
                                JobEntity(
                                    id = 1,
                                    title = "AcudaEU",
                                    url = "https://acudaeu.com.br",
                                    lastExecution = java.time.LocalDateTime.now(),
                                    jobId = UUID.randomUUID(),
                                    enabledJob = true,
                                ),
                                isFetching = isFetching.value,
                                onDeleteClick = {},
                                onVerifyNow = {
                                    scope.launch(Dispatchers.IO) {
                                        verifyService(
                                            jobService,
                                            url = "https://acudaeu.com.br",
                                            isFetching
                                        )
                                    }
                                    true
                                }
                            )
                            JobCard(
                                modifier = Modifier,
                                JobEntity(
                                    id = 1,
                                    title = "Facebood",
                                    url = "https://facebook.com",
                                    lastExecution = java.time.LocalDateTime.now(),
                                    jobId = UUID.randomUUID(),
                                    enabledJob = true,
                                ),
                                isFetching = isFetching.value,
                                onDeleteClick = {},
                                onVerifyNow = {
                                    scope.launch(Dispatchers.IO) {
                                        verifyService(
                                            jobService,
                                            url = "https://facebook.com.br",
                                            isFetching
                                        )
                                    }
                                    true
                                }
                            )
                        }

                    }
                }
            }
        }
    }
}

private suspend fun verifyService(
    jobService: JobService,
    url: String,
    isFetching: MutableState<Boolean>
) {
    try {
        isFetching.value = true;
        val response = jobService.checkJobStatus(url)
        if (response.isSuccessful) {
            Log.i("JOBSERVICE", "Success: $response")
        } else {
            Log.e("JOBSERVICE", "Error")
        }
    } catch (e: Exception) {
        Log.e("JOBSERVICE", "Error: ${e.message}")
    } finally {
        isFetching.value = false
    }
}


fun scheduleJob(context: Context): UUID {

    val jobEntity = JobEntity(
        id = 1,
        "Api Facebook",
        "https://google.com",
        jobId = UUID.randomUUID(),
        enabledJob = true,
        lastExecution = java.time.LocalDateTime.now()
    )

    val workRequest: WorkRequest = PeriodicWorkRequestBuilder<JobWorker>(
        repeatInterval = 15,
        repeatIntervalTimeUnit = TimeUnit.MINUTES
    )
        .setId(jobEntity.jobId)
        .setInputData(workDataOf("title" to jobEntity.title))
        .setInputData(workDataOf("url" to jobEntity.url))
        .setInitialDelay(3, TimeUnit.SECONDS)
        .build()

    WorkManager.getInstance(context.applicationContext).enqueue(workRequest)

    return jobEntity.jobId
}

fun cancelJob(jobId: UUID, context: Context) {
    WorkManager.getInstance(context.applicationContext).cancelWorkById(jobId)
}
