package ru.netology.AuthorizationService.repository;

import org.springframework.stereotype.Repository;
import ru.netology.AuthorizationService.Authorities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class UserRepository {
    public List<Authorities> getUserAuthorities(String user, String password) {
        List<Authorities> authorities = new ArrayList<>();
        if (user.equals("Misha") && password.equals("qwerty")) {
            Collections.addAll(authorities, Authorities.READ, Authorities.WRITE, Authorities.DELETE);
        } else if (user.equals("Varya") && password.equals("asd")) {
            Collections.addAll(authorities, Authorities.READ, Authorities.WRITE);
        } else if (user.equals("Nikita") && password.equals("zxc")) {
            Collections.addAll(authorities, Authorities.READ);
        }
        return authorities;
    }

}