package com.example.activity9.modeldata



import kotlinx.serialization.SerialName

import kotlinx.serialization.Serializable



@Serializable

data class DataSiswa(

    val id: Int = 0,

    val nama: String = "",

    val alamat: String = "",

    @SerialName("telpon") val telfon: String = ""

)