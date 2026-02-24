package ma.enset.billingservice;

import ma.enset.billingservice.entities.Bill;
import ma.enset.billingservice.entities.ProductItem;
import ma.enset.billingservice.feign.InventoryserviceRestClient;
import ma.enset.billingservice.repository.BillRepository;
import ma.enset.billingservice.repository.ProductItemRepository;
import ma.enset.inventoryservice.entities.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner cmdLineRunner(
            BillRepository billRepository, ProductItemRepository productItemRepository) {
        return args -> {
            List<Long> customerIds=List.of(1l,2l,3l);
            List<Long> productIds=List.of(1l,2l,3l);
            customerIds.forEach(clientId ->{
                        Bill bill =new  Bill();
                        bill.setBillingdate(new Date());
                        bill.setCustomerid(clientId);
                        billRepository.save(bill);

                        productIds.forEach(productId ->{
                            ProductItem productItem =new ProductItem();
                            productItem.setPrice(1000*Math.random()*800);
                            productItem.setQuantity(1+new Random().nextInt(20));
                            productItem.setProductid(productId);
                            productItem.setBill(bill);
                            productItemRepository.save(productItem);
                        });

                    }
            );
        };
    }
 }

