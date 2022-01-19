package ru.kata.spring.boot_security.demo.configs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.kata.spring.boot_security.demo.configs.entity.UserDetails;

@Repository
public interface UserRepository extends JpaRepository<UserDetails, Integer> {
}
