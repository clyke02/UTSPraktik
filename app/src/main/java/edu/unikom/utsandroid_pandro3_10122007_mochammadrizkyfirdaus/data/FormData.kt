package edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class FormData(
    val jenisTest: String = "",
    val tanggalTest: String = "",
    val nik: String = "",
    val nama: String = "",
    val tanggalLahir: String = "",
    val jenisKelamin: String = "",
    val hubunganDenganAnda: String = "",
    val isAgreementChecked: Boolean = false
) : Parcelable 