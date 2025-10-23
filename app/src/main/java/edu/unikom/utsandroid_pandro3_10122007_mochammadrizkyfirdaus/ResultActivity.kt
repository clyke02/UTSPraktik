package edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.data.FormData
import edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.databinding.ActivityResultBinding
import edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.databinding.BottomSheetSuccessBinding
import edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.viewmodel.FormViewModel

class ResultActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityResultBinding
    private val viewModel: FormViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        val formData = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("FORM_DATA", FormData::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<FormData>("FORM_DATA")
        }
        
        formData?.let { data ->
            displayFormData(data)
        }
        
        setupClickListeners()
    }
    
    private fun displayFormData(data: FormData) {
        binding.apply {
            tvJenisTestValue.text = data.jenisTest
            tvTanggalTestValue.text = data.tanggalTest
            tvNikValue.text = data.nik
            tvNamaValue.text = data.nama
            tvTanggalLahirValue.text = data.tanggalLahir
            tvJenisKelaminValue.text = data.jenisKelamin
            tvHubunganValue.text = data.hubunganDenganAnda
        }
    }
    
    private fun setupClickListeners() {
        binding.btnDapatkanAkses.setOnClickListener {
            showSuccessBottomSheet()
        }
        
        binding.btnUbah.setOnClickListener {
            finish()
        }
        
        binding.ivBack.setOnClickListener {
            finish()
        }
    }
    
    private fun showSuccessBottomSheet() {
        val bottomSheetBinding = BottomSheetSuccessBinding.inflate(layoutInflater)
        val bottomSheetDialog = BottomSheetDialog(this)
        bottomSheetDialog.setContentView(bottomSheetBinding.root)
        
        bottomSheetBinding.btnOk.setOnClickListener {
            bottomSheetDialog.dismiss()
            viewModel.clearForm()
            
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
        
        bottomSheetDialog.show()
    }
} 