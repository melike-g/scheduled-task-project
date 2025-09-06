package com.scheduledtask.project;

import com.scheduledtask.project.model.Product;
import com.scheduledtask.project.repository.ProductRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.logging.Logger;

@Component
public class ScheduledTasks {

    private static final Logger LOGGER = Logger.getLogger(ScheduledTasks.class.getName());
    private final ProductRepository productRepository;

    public ScheduledTasks(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Her 5 saniyede bir stok seviyesi kontrolünü gerçekleştirir.
     * Görev süresi, application.properties dosyasından okunur.
     */
    @Scheduled(fixedRateString = "${scheduled.task.fixed-rate}")
    public void checkProductStock() {
        LOGGER.info("Zamanlanmış görev çalışıyor: Stok kontrolü yapılıyor...");
        List<Product> lowStockProducts = productRepository.findByStockLessThan(5);

        if (lowStockProducts.isEmpty()) {
            LOGGER.info("Stok seviyesi 5'in altında olan ürün bulunamadı.");
        } else {
            LOGGER.info("Stok seviyesi 5'in altında olan ürünler:");
            for (Product product : lowStockProducts) {
                LOGGER.info("  -> Ürün: " + product.getName() + ", Stok: " + product.getStock());
            }
        }
    }
}