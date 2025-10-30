// Ganti 'com.uts.rpllanjut' dengan nama package Anda
package com.uts.rpllanjut;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// @Repository adalah anotasi Spring untuk 'jembatan' data
@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {
    // KOSONGKAN SAJA
    // Spring Data JPA akan otomatis membuat semua method CRUD
    // (findAll, findById, save, delete) untuk kita.
}