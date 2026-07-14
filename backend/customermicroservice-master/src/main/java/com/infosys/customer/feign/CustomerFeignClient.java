package com.infosys.customer.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="customer-service", url="http://localhost:8081")
public interface CustomerFeignClient {

    @GetMapping("/customers/hello")
    String hello();
}
