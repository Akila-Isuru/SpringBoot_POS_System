package org.example.posbackend.repository;

import jakarta.persistence.criteria.Order;
import org.example.posbackend.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Orders,String> {
}
