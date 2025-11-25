package com.example.project1892.Domain;

import java.util.Date;

public class KhachHang {
    private String id;
    private String hoTen;
    private String soDienThoai;
    private String avatar;
    private String username;
    private String password;
    private String gioiTinh;
    private Date ngaySinh;
    private String taiKhoanDaLienKet;
    private double soDu;
    private String idPhongUaThich;

    public KhachHang() {
    }

    public KhachHang(String id, String hoTen, String soDienThoai, String avatar, String username, String password, String gioiTinh, Date ngaySinh, String taiKhoanDaLienKet, double soDu, String idPhongUaThich) {
        this.id = id;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.avatar = avatar;
        this.username = username;
        this.password = password;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.taiKhoanDaLienKet = taiKhoanDaLienKet;
        this.soDu = soDu;
        this.idPhongUaThich = idPhongUaThich;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getTaiKhoanDaLienKet() {
        return taiKhoanDaLienKet;
    }

    public void setTaiKhoanDaLienKet(String taiKhoanDaLienKet) {
        this.taiKhoanDaLienKet = taiKhoanDaLienKet;
    }

    public double getSoDu() {
        return soDu;
    }

    public void setSoDu(double soDu) {
        this.soDu = soDu;
    }

    public String getIdPhongUaThich() {
        return idPhongUaThich;
    }

    public void setIdPhongUaThich(String idPhongUaThich) {
        this.idPhongUaThich = idPhongUaThich;
    }
}
