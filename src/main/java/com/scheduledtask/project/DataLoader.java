package com.scheduledtask.project;

import com.scheduledtask.project.model.Product;
import com.scheduledtask.project.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Arrays;

/**
 * Uygulama basladiginda veritabanina ornek veriler ekler.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataLoader(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Uygulama basladiginda calisacak kod
        if (productRepository.count() == 0) {
            Product product1 = new Product(null, "Laptop", 15);
            Product product2 = new Product(null, "Mouse", 5);
            Product product3 = new Product(null, "Keyboard", 25);
            Product product4 = new Product(null, "Monitor", 3);
            Product product5 = new Product(null, "Webcam", 1);

            productRepository.saveAll(Arrays.asList(product1, product2, product3, product4, product5));

            System.out.println("Veritabanina ornek urunler eklendi.");
        }
    }
}
