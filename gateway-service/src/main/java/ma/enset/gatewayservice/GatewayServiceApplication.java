package ma.enset.gatewayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
    // Static Routing
   // @Bean
  /*  RouteLocator gatewayroutes(RouteLocatorBuilder builder) {
        return builder.routes().route(predicateSpec -> predicateSpec
                        .path("/customers/**").uri("lb://customer-service"))
                .route(predicateSpec -> predicateSpec
                        .path("/products/**").uri("lb://inventory-service")).build();
    };*/
    // Dynamic routing
   @Bean
    DiscoveryClientRouteDefinitionLocator dynamicRouteLocator(
            ReactiveDiscoveryClient reactiveDiscoveryClient,
            DiscoveryLocatorProperties properties) {
        return new DiscoveryClientRouteDefinitionLocator(reactiveDiscoveryClient,
                properties);

    }
}
