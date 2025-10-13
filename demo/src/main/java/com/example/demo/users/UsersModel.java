package com.example.demo.users;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import javax.lang.model.element.Name;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name="user")
@Table(name= "")

public class UsersModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String login;
    private String password;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }
    @Override
    public Collection<?extends GrantedAuthority> getAuthorities(){
        if(this.role == UserRole.ADMIN) return  List.of(new SimpleGrantedAuthority("ROLE_ADMIN"),
                new  SimpleGrantedAuthority("ROLE_USER"));
        else return List.of(new SimpleGrantedAuthority("USER_ROLE"));
    }



    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
