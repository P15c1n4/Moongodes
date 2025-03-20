package com.moongodes.site.model;

import com.moongodes.site.entity.role.UserRole;

import java.util.UUID;

public class UserModel {

    private UUID userId;
    private String login;
    private String uploadKey;
    private String pass;
    private UserRole role;

    public UserModel(UUID userId, String login, String uploadKey, String pass, UserRole role){
        this.userId = userId;
        this.login = login;
        this.uploadKey = uploadKey;
        this.pass = pass;
        this.role = role;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getUploadKey() {
        return uploadKey;
    }

    public void setUploadKey(String uploadKey) {
        this.uploadKey = uploadKey;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
