package com.example.userbasedlogin.Service;


import com.example.userbasedlogin.Entity.User;
import com.example.userbasedlogin.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public String saveUser(User user) {
        repo.save(user);
        return "User Saved";
    }

    public User validateLogin(String email, String password) {
        User dbUser = repo.findByEmail(email);

        if (dbUser == null) {
            return null;
        }

        if (dbUser.getPassword().equals(password)) {
            return dbUser;
        }

        return null;
    }
}
