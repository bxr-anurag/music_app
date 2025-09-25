package com.example.mymusicapp.ui.theme

import androidx.annotation.DrawableRes
import com.example.mymusicapp.R

data class Lib(@DrawableRes val icon: Int, val name: String)

val library = listOf<Lib>(
    Lib(R.drawable.playlist, "Playlist"),
    Lib(R.drawable.mic, "Artists"),
    Lib(R.drawable.album, "Album"),
    Lib(R.drawable.music, "Songs"),
    Lib(R.drawable.category, "Genre"),
)

