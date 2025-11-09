package com.example.bisadong;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class ViewActivity extends AppCompatActivity {
    private TextView tvNama, tvAlamat, tvJenisKelamin, tvTanggalLahir, tvNomorHp,
            tvAgama, tvEmail, tvCitaCita, tvHobi, tvNamaOrangTua;

    private DataHelper dataHelper;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view);

        setTitle(getString(R.string.title_view));

        dataHelper = new DataHelper(this);
        userId = getIntent().getIntExtra("USER_ID", -1);

        initViews();
        loadUserData();
    }

    private void initViews() {
        tvNama = findViewById(R.id.tvNama);
        tvAlamat = findViewById(R.id.tvAlamat);
        tvJenisKelamin = findViewById(R.id.tvJenisKelamin);
        tvTanggalLahir = findViewById(R.id.tvTanggalLahir);
        tvNomorHp = findViewById(R.id.tvNomorHp);
        tvAgama = findViewById(R.id.tvAgama);
        tvEmail = findViewById(R.id.tvEmail);
        tvCitaCita = findViewById(R.id.tvCitaCita);
        tvHobi = findViewById(R.id.tvHobi);
        tvNamaOrangTua = findViewById(R.id.tvNamaOrangTua);
    }

    private void loadUserData() {
        if (userId != -1) {
            User user = dataHelper.getUserById(userId);
            if (user != null) {
                tvNama.setText(user.getNama());
                tvAlamat.setText(user.getAlamat());
                tvJenisKelamin.setText(user.getJenisKelamin());
                tvTanggalLahir.setText(user.getTanggalLahir());
                tvNomorHp.setText(user.getNomorHp());
                tvAgama.setText(user.getAgama());
                tvEmail.setText(user.getEmail());
                tvCitaCita.setText(user.getCitaCita());
                tvHobi.setText(user.getHobi());
                tvNamaOrangTua.setText(user.getNamaOrangTua());
            }
        }
    }
}