package ru.kata.spring.boot_security.demo.configs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.configs.entity.UserDetails;
import ru.kata.spring.boot_security.demo.configs.repository.UserRepository;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void save(UserDetails user) {
        userRepository.save(user);
    }

    public UserDetails findByUsername(Integer id) {
        return userRepository.findById(id).orElse(null);
    }
    public List<UserDetails> findAll() {
        return userRepository.findAll();
    }
    public void delete(Integer id) {
        userRepository.deleteById(id);
    }
    public void update(Integer id, UserDetails user) {
        userRepository.save(user);
    }


}
