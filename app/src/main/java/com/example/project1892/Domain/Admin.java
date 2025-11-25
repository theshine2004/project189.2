package com.example.project1892.Domain;

public class Admin {
    private String id;
    private String user;
    private String pass;
    private String hoTen;
    private String soDienThoai;

    public Admin() {
    }

    public Admin(String id, String user, String pass, String hoTen, String soDienThoai) {
        this.id = id;
        this.user = user;
        this.pass = pass;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
}
