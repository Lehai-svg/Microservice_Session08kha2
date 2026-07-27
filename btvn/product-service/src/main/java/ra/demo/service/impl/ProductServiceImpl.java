package ra.demo.service.impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.demo.dto.response.Product;
import ra.demo.service.ProductService;


import java.util.List;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    @Override
    @Retry(name = "productRetry", fallbackMethod = "fallbackProductAll")
    @CircuitBreaker(name = "productCircuitBreaker", fallbackMethod = "fallbackProductAll")
    @RateLimiter(name = "productRateLimiter", fallbackMethod = "fallbackProductAll")
    public List<Product> getProducts() {
        try {
            Thread.sleep(50000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return List.of(
                new Product(1L, "Product 1", 10.0, "C01"),
                new Product(2L, "Product 2", 20.0, "C01"),
                new Product(3L, "Product 3", 126.0, "C02"),
                new Product(4L, "Product 4", 15.0, "C03")
        );
    }

    public List<Product> fallbackProductAll(Exception exception) {
        log.error("fallbackProductAll", exception);
        return List.of(new Product(1L, "Product 1", 10.0, "C01"));
    }
}
