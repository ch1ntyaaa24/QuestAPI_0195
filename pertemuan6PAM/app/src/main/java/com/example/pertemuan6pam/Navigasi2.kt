package com.example.pertemuan6pam


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pertemuan6.view.FormIsian
import com.example.pertemuan6.view.TampilData
import com.example.pertemuan6pam.view.TampilData2

enum class Navigasi2 {
    FormulirSaya,
    Detail
}

@Composable
fun DataApp2(
    navController: NavHostController = rememberNavController()
){
    //variabel lokal untuk menyimpan data sementara
    var namaSiswa = ""
    var jkSiswa = ""
    var alamatSiswa = ""

    Scaffold { isiRuang->
        NavHost(
            navController = navController,
            startDestination = Navigasi2.FormulirSaya.name,

            modifier = Modifier.padding(paddingValues = isiRuang)){
            composable(route = Navigasi2.FormulirSaya.name){
                FormIsian (
                    //pilihanJK = JenisK.map { id -> konteks.resources.getString(id) },
                    OnSubmitBtnClick = {
                        navController.navigate(route = Navigasi2.Detail.name)
                    }
                )
            }
            composable(route = Navigasi2.Detail.name){
                TampilData2(
                    nama = namaSiswa,
                    jenisKelamin = jkSiswa,
                    alamat = alamatSiswa,
                    onBackBtnClick = { navController.popBackStack() }
                )
            }
        }
    }
}
private fun cancelAndBackToFormulirSaya(
    navController: NavHostController
) {
    navController.popBackStack(route = Navigasi.FormulirSaya.name, inclusive = false)
}