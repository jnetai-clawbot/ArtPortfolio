package com.jnetai.artportfolio.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ArtDao {
    @Query("SELECT * FROM artworks ORDER BY dateCreated DESC")
    fun getAllArtworks(): Flow<List<Artwork>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArtwork(artwork: Artwork): Long

    @Query("SELECT * FROM artworks WHERE id = :id")
    suspend fun getArtwork(id: Long): Artwork

    @Delete
    suspend fun deleteArtwork(artwork: Artwork)

    @Query("SELECT * FROM artworks WHERE collection = :collection")
    fun getByCollection(collection: String): Flow<List<Artwork>>

    @Query("SELECT DISTINCT collection FROM artworks WHERE collection != ''")
    fun getCollections(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSale(sale: Sale): Long

    @Query("SELECT * FROM sales ORDER BY date DESC")
    fun getAllSales(): Flow<List<Sale>>

    @Query("SELECT * FROM sales WHERE artworkId = :artworkId")
    fun getSalesForArtwork(artworkId: Long): Flow<List<Sale>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExhibition(exhibition: Exhibition): Long

    @Query("SELECT * FROM exhibitions ORDER BY startDate DESC")
    fun getAllExhibitions(): Flow<List<Exhibition>>
}