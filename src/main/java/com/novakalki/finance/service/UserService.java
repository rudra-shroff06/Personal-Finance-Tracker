package com.novakalki.finance.service;

import com.novakalki.finance.UserExistsException;
import com.novakalki.finance.model.User;
import com.novakalki.finance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void addNewUser(User newUser) throws UserExistsException {
        if(userRepository.existsByUsername(newUser.getUsername())) {
            throw new UserExistsException("User Already Exists");
        }
        return;
    }

    public Long authenticateLogin(User user) {
        // check if there exists user with user.username.. if yes then check the password

        return 1L;
    }

}
