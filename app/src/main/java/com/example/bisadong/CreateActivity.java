package com.example.bisadong;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

public class CreateActivity extends AppCompatActivity {
    private EditText etNama, etAlamat, etTanggalLahir, etNomorHp, etEmail, etCitaCita, etHobi, etNamaOrangTua;
    private RadioGroup rgJenisKelamin;
    private Spinner spAgama;
    private Button btnSimpan;
    private DataHelper dataHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create);

        setTitle(getString(R.string.title_create));

        dataHelper = new DataHelper(this);

        initViews();
        setupSpinner();

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveData();
            }
        });
    }

    private void initViews() {
        etNama = findViewById(R.id.etNama);
        etAlamat = findViewById(R.id.etAlamat);
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin);
        etTanggalLahir = findViewById(R.id.etTanggalLahir);
        etNomorHp = findViewById(R.id.etNomorHp);
        spAgama = findViewById(R.id.spAgama);
        etEmail = findViewById(R.id.etEmail);
        etCitaCita = findViewById(R.id.etCitaCita);
        etHobi = findViewById(R.id.etHobi);
        etNamaOrangTua = findViewById(R.id.etNamaOrangTua);
        btnSimpan = findViewById(R.id.btnSimpan);
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.agama_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spAgama.setAdapter(adapter);
    }

    private void saveData() {
        String nama = etNama.getText().toString().trim();
        String alamat = etAlamat.getText().toString().trim();

        int selectedGenderId = rgJenisKelamin.getCheckedRadioButtonId();
        RadioButton selectedGender = findViewById(selectedGenderId);
        String jenisKelamin = selectedGender != null ? selectedGender.getText().toString() : "";

        String tanggalLahir = etTanggalLahir.getText().toString().trim();
        String nomorHp = etNomorHp.getText().toString().trim();
        String agama = spAgama.getSelectedItem().toString();
        String email = etEmail.getText().toString().trim();
        String citaCita = etCitaCita.getText().toString().trim();
        String hobi = etHobi.getText().toString().trim();
        String namaOrangTua = etNamaOrangTua.getText().toString().trim();

        if (nama.isEmpty() || alamat.isEmpty() || jenisKelamin.isEmpty() ||
                tanggalLahir.isEmpty() || nomorHp.isEmpty() || email.isEmpty() ||
                citaCita.isEmpty() || hobi.isEmpty() || namaOrangTua.isEmpty()) {
            Toast.makeText(this, R.string.error_field, Toast.LENGTH_SHORT).show();
            return;
        }

        User user = new User(nama, alamat, jenisKelamin, tanggalLahir, nomorHp,
                agama, email, citaCita, hobi, namaOrangTua);

        long result = dataHelper.insertData(user);
        if (result > 0) {
            Toast.makeText(this, R.string.data_saved, Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show();
        }
    }
}