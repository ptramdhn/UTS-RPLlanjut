// Ganti 'com.uts.rpllanjut' dengan nama package Anda
package com.uts.rpllanjut;

// PENTING: Ganti menjadi @Controller (bukan @RestController)
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // <-- Import baru
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody; // <-- Import baru

// 1. GANTI ANOTASI INI
@Controller
public class SoalController {

    // SOAL 1: Hello WORK
    // 2. TAMBAHKAN @ResponseBody agar Soal 1 tetap mengembalikan teks
    @GetMapping("/hello-work")
    @ResponseBody 
    public String helloWork() {
        return "Hello, WORK!";
    }

    // ----------------------------------------------------
    // BARU: Method untuk MENAMPILKAN form UI
    // ----------------------------------------------------
    @GetMapping("/PersegiPanjang")
    public String tampilkanForm() {
        // Ini akan mengembalikan file: /src/main/resources/templates/kalkulator.html
        return "PersegiPanjang";
    }

    // ----------------------------------------------------
    // SOAL 2: Method untuk MEMPROSES hitungan (dari form)
    // ----------------------------------------------------
    // URL ini harus sama dengan 'action' di form HTML
    @GetMapping("/hitung-persegi")
    public String hitungPersegiPanjang(
            @RequestParam("p") double panjang,
            @RequestParam("l") double lebar,
            Model model) { // <-- Kita butuh 'Model' untuk mengirim data ke HTML
        
        // Logika perhitungan (sama seperti sebelumnya)
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);
        String jenis;

        if (panjang == lebar) {
            jenis = "BUJUR SANGKAR";
        } else {
            jenis = "PERSEGI PANJANG";
        }

        // 3. Kirim semua hasil ke halaman HTML
        // Nama "jenisHasil" harus sama dengan 'th:text="${jenisHasil}"' di HTML
        model.addAttribute("jenisHasil", jenis);
        model.addAttribute("panjangHasil", panjang);
        model.addAttribute("lebarHasil", lebar);
        model.addAttribute("luasHasil", luas);
        model.addAttribute("kelilingHasil", keliling);

        // 4. Kembalikan nama file HTML hasil
        // Ini akan mengembalikan file: /src/main/resources/templates/hasil.html
        return "hasil";
    }
}