package com.kreggscode.german_ukrainianverbs.data.local

import androidx.room.*
import com.kreggscode.german_ukrainianverbs.data.model.GermanVerb
import com.kreggscode.german_ukrainianverbs.data.model.VerbType
import kotlinx.coroutines.flow.Flow

@Dao
interface GermanVerbDao {
    @Query("SELECT * FROM german_verbs ORDER BY frequencyRank ASC")
    fun getAllVerbs(): Flow<List<GermanVerb>>
    
    @Query("SELECT * FROM german_verbs WHERE type = :type ORDER BY frequencyRank ASC")
    fun getVerbsByType(type: VerbType): Flow<List<GermanVerb>>
    
    @Query("SELECT * FROM german_verbs WHERE id = :id")
    suspend fun getVerbById(id: Int): GermanVerb?
    
    @Query("SELECT * FROM german_verbs WHERE infinitive LIKE '%' || :query || '%' OR english LIKE '%' || :query || '%'")
    fun searchVerbs(query: String): Flow<List<GermanVerb>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerb(verb: GermanVerb)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerbs(verbs: List<GermanVerb>)
    
    @Delete
    suspend fun deleteVerb(verb: GermanVerb)
    
    @Query("DELETE FROM german_verbs")
    suspend fun deleteAll()
}
