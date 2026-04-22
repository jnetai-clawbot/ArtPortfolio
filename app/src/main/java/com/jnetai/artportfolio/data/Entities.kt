package com.jnetai.artportfolio.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "artworks")
data class Artwork(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val medium: String,
    val dimensions: String,
    val dateCreated: LocalDate = LocalDate.now(),
    val description: String,
    val price: String = "",
    val collection: String = "",
    val status: String = "available",
    val photoPath: String = ""
)

@Entity(tableName = "sales")
data class Sale(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val artworkId: Long,
    val buyer: String,
    val price: String,
    val date: LocalDate = LocalDate.now(),
    val notes: String = ""
)

@Entity(tableName = "exhibitions")
data class Exhibition(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val location: String,
    val startDate: LocalDate,
    val endDate: LocalDate? = null,
    val notes: String = ""
)