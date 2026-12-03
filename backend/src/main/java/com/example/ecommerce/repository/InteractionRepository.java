package com.example.ecommerce.repository;

import com.example.ecommerce.model.Interaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InteractionRepository extends JpaRepository<Interaction, Long> {
    List<Interaction> findByUserId(String userId);
}
