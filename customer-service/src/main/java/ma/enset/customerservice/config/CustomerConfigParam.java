package ma.enset.customerservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "customer-service.params")
public  record CustomerConfigParam(int x, int y) {

}
