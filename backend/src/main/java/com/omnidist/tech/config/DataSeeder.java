package com.omnidist.tech.config;

import com.omnidist.tech.model.Product;
import com.omnidist.tech.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/** Carga el catálogo inicial solo si la tabla products está vacía. */
@Component
public class DataSeeder implements CommandLineRunner {
    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }
        productRepository.saveAll(List.of(
                new Product(null, "PlayStation 5", "consolas", 499.99, 15, "Consola de siguiente generación"),
                new Product(null, "Xbox Series X", "consolas", 499.99, 12, "Potencia máxima"),
                new Product(null, "Nintendo Switch OLED", "consolas", 349.99, 20, "Pantalla OLED"),
                new Product(null, "Steam Deck", "consolas", 399.99, 8, "Gaming PC portátil"),
                new Product(null, "iPhone 15 Pro Max", "dispositivos", 1199.99, 10, "Chip A17 Pro"),
                new Product(null, "Samsung Galaxy Tab S9", "dispositivos", 849.99, 7, "Pantalla Dynamic AMOLED"),
                new Product(null, "Apple Watch Ultra 2", "dispositivos", 799.99, 14, "GPS dual"),
                new Product(null, "Sony WH-1000XM5", "dispositivos", 349.99, 25, "Cancelación de ruido"),
                new Product(null, "MacBook Pro M3", "herramientas", 1999.99, 5, "Chip M3 Pro"),
                new Product(null, "Dell XPS 15", "herramientas", 1799.99, 6, "RTX 4050"),
                new Product(null, "Impresora 3D Creality K1", "herramientas", 599.99, 4, "Velocidad 600mm/s"),
                new Product(null, "Meta Quest 3", "herramientas", 549.99, 9, "Realidad mixta")
        ));
    }
}
