package ma.enset.billingservice.web;

import ma.enset.billingservice.entities.Bill;
import ma.enset.billingservice.feign.CustomerserviceRestClient;
import ma.enset.billingservice.feign.InventoryserviceRestClient;
import ma.enset.billingservice.repository.BillRepository;
import ma.enset.billingservice.repository.ProductItemRepository;
import ma.enset.billingservice.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BillRestController {
    @Autowired
    private BillRepository billRepository;
    @Autowired
    private ProductItemRepository productItemRepository;
    @Autowired
    private CustomerserviceRestClient customerserviceRestClient;
    @Autowired
    private InventoryserviceRestClient inventoryserviceRestClient;

    @GetMapping("/bills/{id}")
    public Bill getBillById(@PathVariable long id) {
      Bill bill=billRepository.findById(id).get();
      Customer customer = customerserviceRestClient.findCustomerById(bill.getCustomerid());
      bill.setCustomer(customer);
      bill.getProductItemlist().forEach(productItem->{
          productItem.setProduct(inventoryserviceRestClient.getproduct(productItem.getProductid()));;
      });
      return bill;
    }

}
