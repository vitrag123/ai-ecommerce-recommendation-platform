package com.example.ecommerce.repository;

import com.example.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select p from Product p where " +
           "lower(p.name) like lower(concat('%', :term, '%')) or " +
           "lower(p.description) like lower(concat('%', :term, '%')) or " +
           "lower(p.category) like lower(concat('%', :term, '%'))")
    List<Product> search(@Param("term") String term);
}
