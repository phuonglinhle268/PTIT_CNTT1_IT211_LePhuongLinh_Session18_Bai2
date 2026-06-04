package org.example.java_web_service_session18_bai2.repository;

import org.example.java_web_service_session18_bai2.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
