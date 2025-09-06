package com.scheduledtask.project.repository;

import com.scheduledtask.project.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Product entity'si icin veritabani islemlerini saglayan repository.
 * Spring Data JPA sayesinde temel CRUD (Create, Read, Update, Delete) metotlari otomatik olarak saglanir.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Stok adedi belirlenen esigin altinda olan urunleri bulur.
     * Spring Data JPA'in otomatik sorgu olusturma ozelligini kullanir.
     *
     * @param stockEsigi Stok esigi
     * @return Stok adedi esigin altinda olan urunlerin listesi
     */
    java.util.List<Product> findByStockLessThan(int stockEsigi);
}
