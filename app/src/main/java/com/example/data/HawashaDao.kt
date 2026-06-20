package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HawashaDao {
    // Priority order: GOLD = 1, SILVER = 2, FREE = 3, then newest first
    @Query("""
        SELECT * FROM listings 
        ORDER BY 
          CASE promotionalTier 
            WHEN 'GOLD' THEN 1 
            WHEN 'SILVER' THEN 2 
            ELSE 3 
          END, 
          timestamp DESC
    """)
    fun getAllListings(): Flow<List<Listing>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertListing(listing: Listing)

    @Delete
    suspend fun deleteListing(listing: Listing)

    @Query("DELETE FROM listings WHERE id = :id")
    suspend fun deleteListingById(id: Int)


    @Query("SELECT * FROM experts ORDER BY rating DESC")
    fun getAllExperts(): Flow<List<Expert>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExperts(experts: List<Expert>)

    @Delete
    suspend fun deleteExpert(expert: Expert)


    @Query("SELECT * FROM messages ORDER BY timestamp ASC")
    fun getAllMessages(): Flow<List<Message>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: Message)

    @Query("DELETE FROM messages")
    suspend fun clearMessages()


    @Query("SELECT * FROM user_progress WHERE userId = :userId LIMIT 1")
    fun getUserProgress(userId: String = "default_user"): Flow<UserProgress?>

    @Query("SELECT * FROM user_progress WHERE userId = :userId LIMIT 1")
    suspend fun getUserProgressOnce(userId: String): UserProgress?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveUserProgress(progress: UserProgress)


    @Query("SELECT * FROM service_requests ORDER BY timestamp DESC")
    fun getAllServiceRequests(): Flow<List<ServiceRequest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertServiceRequest(request: ServiceRequest)

    @Delete
    suspend fun deleteServiceRequest(request: ServiceRequest)

    @Query("DELETE FROM service_requests WHERE id = :id")
    suspend fun deleteServiceRequestById(id: Int)


    @Query("SELECT * FROM direct_messages ORDER BY timestamp ASC")
    fun getAllDirectMessages(): Flow<List<DirectMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDirectMessage(message: DirectMessage)

    @Query("DELETE FROM direct_messages WHERE chatPartnerPhone = :partnerPhone")
    suspend fun deleteDirectChat(partnerPhone: String)
}
