package com.moongodes.site.model;

import com.moongodes.site.entity.role.UserRole;

import java.util.UUID;

public class UserModel {

    private UUID userId;
    private String userName;
    private String uploadKey;
    private String pass;
    private UserRole role;

    public UserModel(UUID userId, String userName, String uploadKey, String pass, UserRole role){
        this.userId = userId;
        this.userName = userName;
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

    public String getUserName() {
        return userName;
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
