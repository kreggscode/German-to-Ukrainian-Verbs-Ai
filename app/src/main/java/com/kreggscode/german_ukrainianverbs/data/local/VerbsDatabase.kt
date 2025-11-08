package com.kreggscode.german_ukrainianverbs.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.kreggscode.german_ukrainianverbs.data.model.GermanVerb
import com.kreggscode.german_ukrainianverbs.data.model.UkrainianVerbPair

@Database(
    entities = [GermanVerb::class, UkrainianVerbPair::class],
    version = 1,
    exportSchema = true
)
abstract class VerbsDatabase : RoomDatabase() {
    abstract fun germanVerbDao(): GermanVerbDao
    abstract fun ukrainianVerbDao(): UkrainianVerbDao
}
