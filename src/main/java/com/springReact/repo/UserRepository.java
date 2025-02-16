package com.springReact.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springReact.model.UserEntity;


@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long>{

}
