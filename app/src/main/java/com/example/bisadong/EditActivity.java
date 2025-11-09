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

public class EditActivity extends AppCompatActivity {
    private EditText etNama, etAlamat, etTanggalLahir, etNomorHp, etEmail, etCitaCita, etHobi, etNamaOrangTua;
    private RadioGroup rgJenisKelamin;
    private Spinner spAgama;
    private Button btnUpdate;
    private DataHelper dataHelper;
    private int userId;
    private User user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        setTitle(getString(R.string.title_edit));

        dataHelper = new DataHelper(this);
        userId = getIntent().getIntExtra("USER_ID", -1);

        initViews();
        setupSpinner();
        loadUserData();

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateData();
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
        btnUpdate = findViewById(R.id.btnUpdate);
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.agama_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spAgama.setAdapter(adapter);
    }

    private void loadUserData() {
        if (userId != -1) {
            user = dataHelper.getUserById(userId);
            if (user != null) {
                etNama.setText(user.getNama());
                etAlamat.setText(user.getAlamat());

                if (user.getJenisKelamin().equals(getString(R.string.laki_laki))) {
                    rgJenisKelamin.check(R.id.rbLaki);
                } else {
                    rgJenisKelamin.check(R.id.rbPerempuan);
                }

                etTanggalLahir.setText(user.getTanggalLahir());
                etNomorHp.setText(user.getNomorHp());

                // Set spinner selection
                ArrayAdapter<CharSequence> adapter = (ArrayAdapter<CharSequence>) spAgama.getAdapter();
                int position = adapter.getPosition(user.getAgama());
                spAgama.setSelection(position);

                etEmail.setText(user.getEmail());
                etCitaCita.setText(user.getCitaCita());
                etHobi.setText(user.getHobi());
                etNamaOrangTua.setText(user.getNamaOrangTua());
            }
        }
    }

    private void updateData() {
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

        user.setNama(nama);
        user.setAlamat(alamat);
        user.setJenisKelamin(jenisKelamin);
        user.setTanggalLahir(tanggalLahir);
        user.setNomorHp(nomorHp);
        user.setAgama(agama);
        user.setEmail(email);
        user.setCitaCita(citaCita);
        user.setHobi(hobi);
        user.setNamaOrangTua(namaOrangTua);

        int result = dataHelper.updateUser(user);
        if (result > 0) {
            Toast.makeText(this, R.string.data_updated, Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Gagal mengupdate data", Toast.LENGTH_SHORT).show();
        }
    }
}