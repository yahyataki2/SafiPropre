package com.ista.safipropre

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf

// Envoyer un signalement au serveur (simulé)
class ReportUploadWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {

        val description = inputData.getString(KEY_DESCRIPTION)
            ?: return Result.failure()

        val quartier = inputData.getString(KEY_QUARTIER)
            ?: return Result.failure()

        Log.d(TAG, "Envoi du signalement : $description ($quartier)")

        Thread.sleep(3000)

        val ticket = "SP-" + (1000..9999).random()

        applicationContext.getSharedPreferences(
            "safipropre",
            Context.MODE_PRIVATE
        )
            .edit()
            .putString("last_ticket", "$ticket — $quartier")
            .apply()

        Log.d(TAG, "Signalement enregistré : $ticket")

        return Result.success(
            workDataOf(KEY_TICKET to ticket)
        )
    }

    companion object {
        const val TAG = "ReportUpload"
        const val KEY_DESCRIPTION = "description"
        const val KEY_QUARTIER = "quartier"
        const val KEY_TICKET = "ticket"
    }
}
