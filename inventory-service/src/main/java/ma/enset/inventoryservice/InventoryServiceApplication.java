package ma.enset.inventoryservice;

import ma.enset.inventoryservice.entities.Product;
import ma.enset.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner start (ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("Computer").price(12000).quantity(12).build());
            productRepository.save(Product.builder()
                    .name("Phone").price(8000).quantity(21).build());
            productRepository.save(Product.builder()
                    .name("Camera").price(1000).quantity(10).build());
        };
    }
}
