package ma.enset.billingservice.model;

import lombok.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Customer {
    private long id;
    private String name;
    private String email;
}
