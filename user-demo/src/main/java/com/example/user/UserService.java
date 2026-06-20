package com.example.user;



import java.util.List;

import java.util.Optional;



import org.springframework.stereotype.Service;



@Service

public class UserService {



    private final UserRepository userRepository;



    public UserService(UserRepository userRepository) {

        this.userRepository = userRepository;

    }



    public User save(User user) {

        return userRepository.save(user);

    }



    public Optional<User> findById(int id) {

        return userRepository.findById(id);

    }



    public List<User> findAll() {

        return userRepository.findAll();

    }



    public void deleteById(int id) {

        userRepository.deleteById(id);

    }

}