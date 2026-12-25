package com.chuka.srms.dao;

import com.chuka.srms.model.User;
import java.util.List;
import java.util.Optional;

public interface UserDAO {
    void addUser(User user) throws Exception;
    void updateUser(User user) throws Exception;
    Optional<User> getUserByUsername(String username) throws Exception;
    List<User> getAllUsers() throws Exception;
}