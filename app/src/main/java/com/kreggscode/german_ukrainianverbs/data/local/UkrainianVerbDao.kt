package com.kreggscode.german_ukrainianverbs.data.local

import androidx.room.*
import com.kreggscode.german_ukrainianverbs.data.model.UkrainianVerbPair
import kotlinx.coroutines.flow.Flow

@Dao
interface UkrainianVerbDao {
    @Query("SELECT * FROM ukrainian_verbs ORDER BY frequencyRank ASC")
    fun getAllVerbPairs(): Flow<List<UkrainianVerbPair>>
    
    @Query("SELECT * FROM ukrainian_verbs WHERE id = :id")
    suspend fun getVerbPairById(id: Int): UkrainianVerbPair?
    
    @Query("SELECT * FROM ukrainian_verbs WHERE imperfectiveCyrillic LIKE '%' || :query || '%' OR perfectiveCyrillic LIKE '%' || :query || '%' OR english LIKE '%' || :query || '%'")
    fun searchVerbPairs(query: String): Flow<List<UkrainianVerbPair>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerbPair(verbPair: UkrainianVerbPair)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerbPairs(verbPairs: List<UkrainianVerbPair>)
    
    @Delete
    suspend fun deleteVerbPair(verbPair: UkrainianVerbPair)
    
    @Query("DELETE FROM ukrainian_verbs")
    suspend fun deleteAll()
}
