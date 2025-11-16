package com.techgirl.spring_statemachine.repository;

import com.techgirl.spring_statemachine.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository <Order, Long>{
}
