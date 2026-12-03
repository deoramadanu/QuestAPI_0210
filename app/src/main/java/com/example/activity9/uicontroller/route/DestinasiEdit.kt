package com.example.activity9.uicontroller.route

import com.example.activity9.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit_siswa"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "IdSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}