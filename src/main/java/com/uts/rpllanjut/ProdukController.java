// Ganti 'com.uts.rpllanjut' dengan nama package Anda
package com.uts.rpllanjut;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; // <-- GANTI DARI @RestController
import org.springframework.ui.Model; // <-- IMPORT BARU
import org.springframework.web.bind.annotation.*;

// GANTI @RestController menjadi @Controller
// GANTI @RequestMapping ke "/produk" agar lebih rapi
@Controller
@RequestMapping("/produk")
public class ProdukController {

    @Autowired
    private ProdukRepository produkRepository;

    // --- READ (ALL) ---
    // (GET) http://localhost:8080/produk
    // Method ini akan menampilkan halaman daftar produk
    @GetMapping
    public String listProduk(Model model) {
        // Ambil semua produk dari database
        model.addAttribute("semuaProduk", produkRepository.findAll());
        // Kembalikan nama file HTML: "produk-list.html"
        return "produk-list";
    }

    // --- CREATE (Part 1: Menampilkan Form) ---
    // (GET) http://localhost:8080/produk/baru
    @GetMapping("/baru")
    public String showNewProdukForm(Model model) {
        // Buat objek Produk kosong untuk diisi oleh form
        model.addAttribute("produk", new Produk());
        // Kembalikan nama file HTML: "produk-form.html"
        return "produk-form";
    }

    // --- CREATE (Part 2: Menyimpan Data dari Form) ---
    // (POST) http://localhost:8080/produk/simpan
    @PostMapping("/simpan")
    public String saveProduk(@ModelAttribute("produk") Produk produk) {
        // Simpan objek produk (baik baru atau yg di-update) ke database
        produkRepository.save(produk);
        // Arahkan kembali (redirect) ke halaman daftar produk
        return "redirect:/produk";
    }

    // --- UPDATE (Part 1: Menampilkan Form Edit) ---
    // (GET) http://localhost:8080/produk/edit/1
    @GetMapping("/edit/{id}")
    public String showEditProdukForm(@PathVariable Long id, Model model) {
        // 1. Cari produk di database berdasarkan ID
        Produk produk = produkRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid produk Id:" + id));
        
        // 2. Kirim produk yg ditemukan itu ke form
        model.addAttribute("produk", produk);
        // 3. Tampilkan lagi "produk-form.html" (kita pakai form yg sama)
        return "produk-form";
    }

    // --- DELETE ---
    // (GET) http://localhost:8080/produk/hapus/1
    @GetMapping("/hapus/{id}")
    public String deleteProduk(@PathVariable Long id) {
        // Hapus produk berdasarkan ID
        produkRepository.deleteById(id);
        // Arahkan kembali ke halaman daftar produk
        return "redirect:/produk";
    }
}