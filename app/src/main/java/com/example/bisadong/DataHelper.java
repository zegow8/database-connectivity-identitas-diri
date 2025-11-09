package com.example.bisadong;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DataHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "bisadong.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_NAME = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAMA = "nama";
    private static final String COLUMN_ALAMAT = "alamat";
    private static final String COLUMN_JENIS_KELAMIN = "jenis_kelamin";
    private static final String COLUMN_TANGGAL_LAHIR = "tanggal_lahir";
    private static final String COLUMN_NOMOR_HP = "nomor_hp";
    private static final String COLUMN_AGAMA = "agama";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_CITA_CITA = "cita_cita";
    private static final String COLUMN_HOBI = "hobi";
    private static final String COLUMN_NAMA_ORANG_TUA = "nama_orang_tua";

    public DataHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAMA + " TEXT, " +
                COLUMN_ALAMAT + " TEXT, " +
                COLUMN_JENIS_KELAMIN + " TEXT, " +
                COLUMN_TANGGAL_LAHIR + " TEXT, " +
                COLUMN_NOMOR_HP + " TEXT, " +
                COLUMN_AGAMA + " TEXT, " +
                COLUMN_EMAIL + " TEXT, " +
                COLUMN_CITA_CITA + " TEXT, " +
                COLUMN_HOBI + " TEXT, " +
                COLUMN_NAMA_ORANG_TUA + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long insertData(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAMA, user.getNama());
        values.put(COLUMN_ALAMAT, user.getAlamat());
        values.put(COLUMN_JENIS_KELAMIN, user.getJenisKelamin());
        values.put(COLUMN_TANGGAL_LAHIR, user.getTanggalLahir());
        values.put(COLUMN_NOMOR_HP, user.getNomorHp());
        values.put(COLUMN_AGAMA, user.getAgama());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_CITA_CITA, user.getCitaCita());
        values.put(COLUMN_HOBI, user.getHobi());
        values.put(COLUMN_NAMA_ORANG_TUA, user.getNamaOrangTua());

        long result = db.insert(TABLE_NAME, null, values);
        db.close();
        return result;
    }

    public List<User> getAllUsers() {
        List<User> userList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NAME;
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                User user = new User();
                user.setId(cursor.getInt(0));
                user.setNama(cursor.getString(1));
                user.setAlamat(cursor.getString(2));
                user.setJenisKelamin(cursor.getString(3));
                user.setTanggalLahir(cursor.getString(4));
                user.setNomorHp(cursor.getString(5));
                user.setAgama(cursor.getString(6));
                user.setEmail(cursor.getString(7));
                user.setCitaCita(cursor.getString(8));
                user.setHobi(cursor.getString(9));
                user.setNamaOrangTua(cursor.getString(10));
                userList.add(user);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return userList;
    }

    public User getUserById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME, null, COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);

        User user = null;
        if (cursor != null && cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(0));
            user.setNama(cursor.getString(1));
            user.setAlamat(cursor.getString(2));
            user.setJenisKelamin(cursor.getString(3));
            user.setTanggalLahir(cursor.getString(4));
            user.setNomorHp(cursor.getString(5));
            user.setAgama(cursor.getString(6));
            user.setEmail(cursor.getString(7));
            user.setCitaCita(cursor.getString(8));
            user.setHobi(cursor.getString(9));
            user.setNamaOrangTua(cursor.getString(10));
            cursor.close();
        }
        db.close();
        return user;
    }

    public int updateUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAMA, user.getNama());
        values.put(COLUMN_ALAMAT, user.getAlamat());
        values.put(COLUMN_JENIS_KELAMIN, user.getJenisKelamin());
        values.put(COLUMN_TANGGAL_LAHIR, user.getTanggalLahir());
        values.put(COLUMN_NOMOR_HP, user.getNomorHp());
        values.put(COLUMN_AGAMA, user.getAgama());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_CITA_CITA, user.getCitaCita());
        values.put(COLUMN_HOBI, user.getHobi());
        values.put(COLUMN_NAMA_ORANG_TUA, user.getNamaOrangTua());

        return db.update(TABLE_NAME, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(user.getId())});
    }

    public void deleteUser(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public List<User> searchUsers(String keyword) {
        List<User> userList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_NAME + " WHERE " +
                COLUMN_NAMA + " LIKE ? OR " +
                COLUMN_ALAMAT + " LIKE ? OR " +
                COLUMN_EMAIL + " LIKE ? OR " +
                COLUMN_NOMOR_HP + " LIKE ?";
        Cursor cursor = db.rawQuery(query, new String[]{
                "%" + keyword + "%",
                "%" + keyword + "%",
                "%" + keyword + "%",
                "%" + keyword + "%"
        });

        if (cursor.moveToFirst()) {
            do {
                User user = new User();
                user.setId(cursor.getInt(0));
                user.setNama(cursor.getString(1));
                user.setAlamat(cursor.getString(2));
                user.setJenisKelamin(cursor.getString(3));
                user.setTanggalLahir(cursor.getString(4));
                user.setNomorHp(cursor.getString(5));
                user.setAgama(cursor.getString(6));
                user.setEmail(cursor.getString(7));
                user.setCitaCita(cursor.getString(8));
                user.setHobi(cursor.getString(9));
                user.setNamaOrangTua(cursor.getString(10));
                userList.add(user);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return userList;
    }
}