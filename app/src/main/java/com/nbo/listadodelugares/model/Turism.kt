package com.nbo.listadodelugares.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Turism(
    val id:Int,
    val name: String,
    val ubication: String,
    val coord: String,
    val photo: String,
    val description: String
) : Parcelable
