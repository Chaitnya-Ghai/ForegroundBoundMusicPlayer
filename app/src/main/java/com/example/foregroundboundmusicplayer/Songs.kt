package com.example.foregroundboundmusicplayer

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes

data class Track(
    val name: String,
    val desc: String,
    @RawRes val id: Int,
    @DrawableRes val image:Int
){
    constructor():this("","",R.raw.mere_banke_bihari_lal,R.drawable.music)
}

val songs = listOf(
    Track(
        name = "mere Banke Bihari Lal",
        desc = "Second song description",
        R.raw.mere_banke_bihari_lal,
        R.drawable.krishna,
    ),Track(
        name = "Mithe Ras-se Bharyo Radha Rani Lage",
        desc = "Third song description",
        R.raw.mithe_ras_se_bharyo_radha_rani_lage,
        R.drawable.radha,
    ),Track(
        name = "Shyama aan_baso Vrindavan mein",
        desc = "Four song description",
        R.raw.shyama_aan_baso_vrindavan_mein,
        R.drawable.two,
    )
)