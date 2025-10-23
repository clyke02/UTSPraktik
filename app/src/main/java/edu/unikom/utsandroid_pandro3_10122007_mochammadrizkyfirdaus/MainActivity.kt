package edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.RadioButton
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.databinding.ActivityMainBinding
import edu.unikom.utsandroid_pandro3_10122007_mochammadrizkyfirdaus.viewmodel.FormViewModel
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private val viewModel: FormViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        setupListeners()
        observeViewModel()
    }
    
    private fun setupListeners() {
        // Jenis Tes Radio Group
        binding.radioGroupJenisTes.setOnCheckedChangeListener { group, checkedId ->
            val selectedRadio = findViewById<RadioButton>(checkedId)
            selectedRadio?.let {
                viewModel.updateJenisTest(it.text.toString())
            }
        }
        
        // Tanggal Test DatePicker
        binding.etTanggalTest.setOnClickListener {
            showDatePicker { date ->
                binding.etTanggalTest.setText(date)
                viewModel.updateTanggalTest(date)
            }
        }
        
        // NIK EditText
        binding.etNik.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.updateNik(s.toString())
            }
        })
        
        // Nama EditText
        binding.etNama.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.updateNama(s.toString())
            }
        })
        
        // Tanggal Lahir DatePicker
        binding.etTanggalLahir.setOnClickListener {
            showDatePicker { date ->
                binding.etTanggalLahir.setText(date)
                viewModel.updateTanggalLahir(date)
            }
        }
        
        // Jenis Kelamin Radio Group
        binding.radioGroupJenisKelamin.setOnCheckedChangeListener { group, checkedId ->
            val selectedRadio = findViewById<RadioButton>(checkedId)
            selectedRadio?.let {
                viewModel.updateJenisKelamin(it.text.toString())
            }
        }
        
        // Hubungan Radio Group
        binding.radioGroupHubungan.setOnCheckedChangeListener { group, checkedId ->
            val selectedRadio = findViewById<RadioButton>(checkedId)
            selectedRadio?.let {
                viewModel.updateHubunganDenganAnda(it.text.toString())
            }
        }
        
        // Agreement Checkbox
        binding.checkboxAgreement.setOnCheckedChangeListener { _, isChecked ->
            viewModel.updateAgreementStatus(isChecked)
        }
        
        // Submit Button
        binding.btnSimpan.setOnClickListener {
            viewModel.formData.value?.let { formData ->
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("FORM_DATA", formData)
                startActivity(intent)
            }
        }
    }
    
    private fun observeViewModel() {
        viewModel.isValidForm.observe(this) { isValid ->
            binding.btnSimpan.isEnabled = isValid
        }
        
        viewModel.formData.observe(this) { formData ->
            // Update UI if needed when returning from ResultActivity
            if (formData.jenisTest.isEmpty() && 
                formData.tanggalTest.isEmpty() && 
                formData.nik.isEmpty() && 
                formData.nama.isEmpty() && 
                formData.tanggalLahir.isEmpty() && 
                formData.jenisKelamin.isEmpty() && 
                formData.hubunganDenganAnda.isEmpty() && 
                !formData.isAgreementChecked) {
                clearForm()
            }
        }
    }
    
    private fun showDatePicker(onDateSelected: (String) -> Unit) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        
        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(selectedYear, selectedMonth, selectedDay)
                
                val dateFormat = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))
                val formattedDate = dateFormat.format(selectedDate.time)
                
                onDateSelected(formattedDate)
            },
            year, month, day
        )
        
        datePickerDialog.show()
    }
    
    private fun clearForm() {
        binding.apply {
            radioGroupJenisTes.clearCheck()
            etTanggalTest.setText("")
            etNik.setText("")
            etNama.setText("")
            etTanggalLahir.setText("")
            radioGroupJenisKelamin.clearCheck()
            radioGroupHubungan.clearCheck()
            checkboxAgreement.isChecked = false
        }
    }
    
    override fun onResume() {
        super.onResume()
        // Clear form when returning from ResultActivity if needed
        viewModel.formData.value?.let { formData ->
            if (formData.jenisTest.isEmpty()) {
                clearForm()
            }
        }
    }
}