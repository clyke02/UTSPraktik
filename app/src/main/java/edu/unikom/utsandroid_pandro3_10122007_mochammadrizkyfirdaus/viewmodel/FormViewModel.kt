package edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.data.FormData

class FormViewModel : ViewModel() {
    
    private val _formData = MutableLiveData<FormData>()
    val formData: MutableLiveData<FormData> = _formData
    
    private val _isValidForm = MutableLiveData<Boolean>()
    val isValidForm: MutableLiveData<Boolean> = _isValidForm
    
    init {
        _formData.value = FormData()
        _isValidForm.value = false
    }
    
    fun updateJenisTest(jenisTest: String) {
        val currentData = _formData.value ?: FormData()
        _formData.value = currentData.copy(jenisTest = jenisTest)
        validateForm()
    }
    
    fun updateTanggalTest(tanggal: String) {
        val currentData = _formData.value ?: FormData()
        _formData.value = currentData.copy(tanggalTest = tanggal)
        validateForm()
    }
    
    fun updateNik(nik: String) {
        val currentData = _formData.value ?: FormData()
        _formData.value = currentData.copy(nik = nik)
        validateForm()
    }
    
    fun updateNama(nama: String) {
        val currentData = _formData.value ?: FormData()
        _formData.value = currentData.copy(nama = nama)
        validateForm()
    }
    
    fun updateTanggalLahir(tanggal: String) {
        val currentData = _formData.value ?: FormData()
        _formData.value = currentData.copy(tanggalLahir = tanggal)
        validateForm()
    }
    
    fun updateJenisKelamin(jenisKelamin: String) {
        val currentData = _formData.value ?: FormData()
        _formData.value = currentData.copy(jenisKelamin = jenisKelamin)
        validateForm()
    }
    
    fun updateHubunganDenganAnda(hubungan: String) {
        val currentData = _formData.value ?: FormData()
        _formData.value = currentData.copy(hubunganDenganAnda = hubungan)
        validateForm()
    }
    
    fun updateAgreementStatus(isChecked: Boolean) {
        val currentData = _formData.value ?: FormData()
        _formData.value = currentData.copy(isAgreementChecked = isChecked)
        validateForm()
    }
    
    private fun validateForm() {
        val data = _formData.value ?: return
        val isValid = data.jenisTest.isNotEmpty() &&
                data.tanggalTest.isNotEmpty() &&
                data.nik.isNotEmpty() &&
                data.nama.isNotEmpty() &&
                data.tanggalLahir.isNotEmpty() &&
                data.jenisKelamin.isNotEmpty() &&
                data.hubunganDenganAnda.isNotEmpty() &&
                data.isAgreementChecked
        
        _isValidForm.value = isValid
    }
    
    fun clearForm() {
        _formData.value = FormData()
        _isValidForm.value = false
    }
} 