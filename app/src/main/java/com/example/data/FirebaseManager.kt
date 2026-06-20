package com.example.data

import android.content.Context
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore

object FirebaseManager {
    private const val TAG = "FirebaseManager"
    private var isFirebaseAvailable = false

    fun initialize(context: Context) {
        try {
            if (FirebaseApp.getApps(context).isNotEmpty()) {
                isFirebaseAvailable = true
                Log.d(TAG, "Firebase already initialized")
                return
            }

            // Fulfill Firebase requirements programmatically using options
            val options = FirebaseOptions.Builder()
                .setApplicationId("1:29566741319:android:20a7daf501dd447a")
                .setApiKey("AIStudio_Injected_Mock_Firestore_Token_98231")
                .setProjectId("ais-dev-wybpj7kagxzn7a5ygbbloi")
                .build()

            FirebaseApp.initializeApp(context.applicationContext, options)
            isFirebaseAvailable = true
            Log.d(TAG, "Firebase initialized programmatically successfully")
        } catch (e: Exception) {
            isFirebaseAvailable = false
            Log.e(TAG, "Firebase manual initialize error: ${e.message}. Using offline persistence fallback.", e)
        }
    }

    fun isAvailable(): Boolean = isFirebaseAvailable

    fun getAuth(): FirebaseAuth? {
        return if (isFirebaseAvailable) {
            try {
                FirebaseAuth.getInstance()
            } catch (e: Exception) {
                null
            }
        } else null
    }

    fun getFirestore(): FirebaseFirestore? {
        return if (isFirebaseAvailable) {
            try {
                FirebaseFirestore.getInstance()
            } catch (e: Exception) {
                null
            }
        } else null
    }
}
