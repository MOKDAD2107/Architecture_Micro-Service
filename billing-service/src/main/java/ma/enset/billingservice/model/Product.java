package ma.enset.billingservice.model;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor @Builder
public class Product {
    private long id;
    private String name;
    private double price;
    private int quantity;
}
