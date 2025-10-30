// Ganti 'com.uts.rpllanjut' dengan nama package Anda
package com.uts.rpllanjut;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// @Entity memberitahu Spring Data JPA bahwa ini adalah tabel database
@Entity
public class Produk {

    // @Id adalah Primary Key
    // @GeneratedValue memberitahu database untuk membuat ID-nya secara otomatis
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;
    private double harga;

    // --- Constructor, Getters, dan Setters ---
    // JPA membutuhkan constructor kosong
    public Produk() {
    }

    // Constructor untuk kemudahan
    public Produk(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    // --- Eclipse bisa membuat ini otomatis ---
    // --- Klik kanan -> Source -> Generate Getters and Setters... ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
}