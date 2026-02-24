package ma.enset.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;

import ma.enset.billingservice.model.Customer;

import java.util.Date;
import java.util.List;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Bill {
    @Id @GeneratedValue
    private long id;
    private Date billingdate;
    private long customerid;
    @OneToMany(mappedBy = "bill")

    private List<ProductItem> productItemlist;
    @Transient
    // indique au JPA que cet attribut, on peut le garder dans la class,
    // mais il n'est pas represente dans la base de donnee
    private Customer customer;


}
