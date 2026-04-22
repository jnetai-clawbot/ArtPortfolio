package com.jnetai.artportfolio

import android.app.Application
import com.jnetai.artportfolio.data.ArtDatabase

class ArtApp : Application() {
    val database by lazy { ArtDatabase.getInstance(this) }
}