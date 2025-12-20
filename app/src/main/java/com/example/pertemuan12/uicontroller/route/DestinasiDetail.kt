package com.example.pertemuan12.uicontroller.route

import com.example.pertemuan12.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "item_detail"
    override val titleRes = R.string.detail_siswa

    const val itemIdArg = "itemId"
    val routeWithArgs = "$route/{$itemIdArg}"
}
