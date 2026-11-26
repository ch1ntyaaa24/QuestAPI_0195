package com.example.pertemuan10.uicontroller.route

import com.example.pertemuan10.R
import com.example.pertemuan10.uicontroller.DestinasiNavigasi

interface DestinasiNavigasi {
    val route: String
    val titleRes: Int
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "item_entry"
    override val titleRes = R.string.entry_siswa
}