package com.example.bisadong;

public class User {
    private int id;
    private String nama;
    private String alamat;
    private String jenisKelamin;
    private String tanggalLahir;
    private String nomorHp;
    private String agama;
    private String email;
    private String citaCita;
    private String hobi;
    private String namaOrangTua;

    public User() {
    }

    public User(String nama, String alamat, String jenisKelamin, String tanggalLahir,
                String nomorHp, String agama, String email, String citaCita,
                String hobi, String namaOrangTua) {
        this.nama = nama;
        this.alamat = alamat;
        this.jenisKelamin = jenisKelamin;
        this.tanggalLahir = tanggalLahir;
        this.nomorHp = nomorHp;
        this.agama = agama;
        this.email = email;
        this.citaCita = citaCita;
        this.hobi = hobi;
        this.namaOrangTua = namaOrangTua;
    }

    // Getter and Setter methods
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getTanggalLahir() {
        return tanggalLahir;
    }

    public void setTanggalLahir(String tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    public String getNomorHp() {
        return nomorHp;
    }

    public void setNomorHp(String nomorHp) {
        this.nomorHp = nomorHp;
    }

    public String getAgama() {
        return agama;
    }

    public void setAgama(String agama) {
        this.agama = agama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCitaCita() {
        return citaCita;
    }

    public void setCitaCita(String citaCita) {
        this.citaCita = citaCita;
    }

    public String getHobi() {
        return hobi;
    }

    public void setHobi(String hobi) {
        this.hobi = hobi;
    }

    public String getNamaOrangTua() {
        return namaOrangTua;
    }

    public void setNamaOrangTua(String namaOrangTua) {
        this.namaOrangTua = namaOrangTua;
    }
}