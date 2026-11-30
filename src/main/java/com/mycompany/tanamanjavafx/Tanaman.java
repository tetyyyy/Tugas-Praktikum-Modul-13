package com.mycompany.tanamanjavafx;

public class Tanaman {
    private String nama;
    private String jenis;
    private int umur;
    private String kondisi;

    public Tanaman(String nama, String jenis, int umur, String kondisi) {
        this.nama = nama; this.jenis = jenis;
        this.umur = umur; this.kondisi = kondisi;
    }
    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public int getUmur() { return umur; }
    public String getKondisi() { return kondisi; }

    public String getInfoTeks() {
        return "Nama: " + nama + " | Jenis: " + jenis + " | Umur: " + umur + " hari | Kondisi: " + kondisi;
    }
}
