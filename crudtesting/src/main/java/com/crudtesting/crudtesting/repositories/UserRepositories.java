package com.crudtesting.crudtesting.repositories;


import com.crudtesting.crudtesting.entities.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositories extends JpaRepository<UsersEntity,Long> {
}
