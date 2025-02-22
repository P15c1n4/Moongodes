package com.moongodes.site.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
public class UserEntity implements UserDetails {

    @Id
    @Column(name = "userId")
    private UUID userId;

    @Column(name = "userName")
    private String userName;

    @Column(name = "uploadKey")
    private String uploadKey;

    @Column(name = "pass")
    private String password;

    @Column(name = "active")
    private boolean active;

    @Column(name = "role")
    private UserRole role;

    public UserEntity(){}

    public UserEntity(UUID userId, String userName, String uploadKey, String password, boolean active, UserRole role){
        this.userId = userId;
        this.userName = userName;
        this.uploadKey = uploadKey;
        this.password = password;
        this.active = active;
        this.role = role;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUploadKey() {
        return uploadKey;
    }

    public void setUploadKey(String uploadKey) {
        this.uploadKey = uploadKey;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getUsername() {
        return userName;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if(this.role == UserRole.ADMIN) {
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"),
                    new SimpleGrantedAuthority("ROLE_CONFIRMED"),
                    new SimpleGrantedAuthority("ROLE_USER"));
        }

        if(this.role == UserRole.CONFIRMED) {
            return List.of(new SimpleGrantedAuthority("ROLE_CONFIRMED"),
                    new SimpleGrantedAuthority("ROLE_USER"));
        }
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String toString(){
        return String.format("ID: %s\nUserName: %s\nUploadKey: %s\nPassword: %s",getUserId(),getUsername(),getUploadKey(),getPassword());
    }

}
