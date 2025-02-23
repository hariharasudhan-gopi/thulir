package com.springReact.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springReact.model.ProductOrderStatusEntity;

@Repository
public interface ProductOrderStatusRepository extends JpaRepository<ProductOrderStatusEntity, Long>{

}
