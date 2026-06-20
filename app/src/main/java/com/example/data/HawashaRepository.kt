package com.example.data

import android.util.Log
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class HawashaRepository(private val dao: HawashaDao) {

    val allListings: Flow<List<Listing>> = dao.getAllListings()
    val allExperts: Flow<List<Expert>> = dao.getAllExperts()
    val allMessages: Flow<List<Message>> = dao.getAllMessages()
    val allDirectMessages: Flow<List<DirectMessage>> = dao.getAllDirectMessages()
    val userProgress: Flow<UserProgress?> = dao.getUserProgress()
    val allServiceRequests: Flow<List<ServiceRequest>> = dao.getAllServiceRequests()

    fun getUserProgressFlow(userId: String): Flow<UserProgress?> {
        return dao.getUserProgress(userId)
    }

    suspend fun getUserProgressOnce(userId: String): UserProgress? {
        return dao.getUserProgressOnce(userId)
    }

    suspend fun insertListing(listing: Listing) {
        dao.insertListing(listing)
        syncListingToFirestore(listing)
    }

    suspend fun deleteListing(listing: Listing) {
        dao.deleteListing(listing)
        deleteListingFromFirestore(listing)
    }

    suspend fun deleteListingById(id: Int) {
        dao.deleteListingById(id)
    }

    suspend fun addMessage(message: Message) {
        dao.insertMessage(message)
    }

    suspend fun clearMessages() {
        dao.clearMessages()
    }

    suspend fun insertExperts(experts: List<Expert>) {
        dao.insertExperts(experts)
    }

    suspend fun deleteExpert(expert: Expert) {
        dao.deleteExpert(expert)
    }

    suspend fun saveUserProgress(progress: UserProgress) {
        dao.saveUserProgress(progress)
        syncUserProgressToFirestore(progress)
    }

    suspend fun insertServiceRequest(request: ServiceRequest) {
        dao.insertServiceRequest(request)
    }

    suspend fun deleteServiceRequest(request: ServiceRequest) {
        dao.deleteServiceRequest(request)
    }

    suspend fun deleteServiceRequestById(id: Int) {
        dao.deleteServiceRequestById(id)
    }

    suspend fun insertDirectMessage(message: DirectMessage) {
        dao.insertDirectMessage(message)
    }

    suspend fun deleteDirectChat(partnerPhone: String) {
        dao.deleteDirectChat(partnerPhone)
    }

    // --- Firebase Sync Helpers ---

    private fun syncListingToFirestore(listing: Listing) {
        val firestore = FirebaseManager.getFirestore() ?: return
        try {
            val firestoreListing = hashMapOf(
                "title" to listing.title,
                "description" to listing.description,
                "price" to listing.price,
                "category" to listing.category,
                "location" to listing.location,
                "promotionalTier" to listing.promotionalTier,
                "phone" to listing.phone,
                "ownerName" to listing.ownerName,
                "timestamp" to listing.timestamp
            )
            firestore.collection("listings")
                .document(listing.id.toString())
                .set(firestoreListing)
                .addOnSuccessListener {
                    Log.d("FirestoreSync", "Successfully synced listing ${listing.title} to Firestore")
                }
                .addOnFailureListener { e ->
                    Log.e("FirestoreSync", "Failed to sync listing: ${e.message}")
                }
        } catch (e: Exception) {
            Log.e("FirestoreSync", "Firestore sync exception: ${e.message}")
        }
    }

    private fun deleteListingFromFirestore(listing: Listing) {
        val firestore = FirebaseManager.getFirestore() ?: return
        try {
            firestore.collection("listings")
                .document(listing.id.toString())
                .delete()
        } catch (e: Exception) {
            Log.e("FirestoreSync", "Firestore deletion exception: ${e.message}")
        }
    }

    private fun syncUserProgressToFirestore(progress: UserProgress) {
        val firestore = FirebaseManager.getFirestore() ?: return
        try {
            val progressMap = hashMapOf(
                "appliedJobs" to progress.appliedJobs,
                "appliedEvents" to progress.appliedEvents,
                "accountTier" to progress.accountTier,
                "username" to progress.username,
                "phone" to progress.phone,
                "location" to progress.location
            )
            firestore.collection("users")
                .document(progress.userId)
                .set(progressMap)
        } catch (e: Exception) {
            Log.e("FirestoreSync", "Firestore User sync exception: ${e.message}")
        }
    }
}
