package edu.university.model;

public class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;

    // Constructor kosong
    public Mahasiswa() {}

    // Constructor lengkap
    public Mahasiswa(String nim, String nama, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
    }

    public String getKategoriIPK() {
        if (ipk >= 3.5) return "Cumlaude";
        else if (ipk >= 3.0) return "Sangat Memuaskan";
        else if (ipk >= 2.5) return "Memuaskan";
        else return "Perlu Perbaikan";
    }

    public void tampilkan() {
        System.out.println(nim + " - " + nama + " - " + ipk + " - " + getKategoriIPK());
    }
}