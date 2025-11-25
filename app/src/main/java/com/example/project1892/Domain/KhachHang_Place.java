package com.example.project1892.Domain;

import java.util.Date;

public class KhachHang_Place {
    private String idBooking;
    private String idKhachHang;
    private String idPlace;
    private String idPhong;
    private Date thoiGianNhan;
    private Date thoiGianTra;
    private int soLuongPhong;
    private String idDiscount;
    private double thanhTien;
    private String phuongThucThanhToan;

    public KhachHang_Place() {
    }

    public KhachHang_Place(String idBooking, String idKhachHang, String idPlace, String idPhong, Date thoiGianNhan, Date thoiGianTra, int soLuongPhong, String idDiscount, double thanhTien, String phuongThucThanhToan) {
        this.idBooking = idBooking;
        this.idKhachHang = idKhachHang;
        this.idPlace = idPlace;
        this.idPhong = idPhong;
        this.thoiGianNhan = thoiGianNhan;
        this.thoiGianTra = thoiGianTra;
        this.soLuongPhong = soLuongPhong;
        this.idDiscount = idDiscount;
        this.thanhTien = thanhTien;
        this.phuongThucThanhToan = phuongThucThanhToan;
    }

    public String getIdBooking() {
        return idBooking;
    }

    public void setIdBooking(String idBooking) {
        this.idBooking = idBooking;
    }

    public String getIdKhachHang() {
        return idKhachHang;
    }

    public void setIdKhachHang(String idKhachHang) {
        this.idKhachHang = idKhachHang;
    }

    public String getIdPlace() {
        return idPlace;
    }

    public void setIdPlace(String idPlace) {
        this.idPlace = idPlace;
    }

    public String getIdPhong() {
        return idPhong;
    }

    public void setIdPhong(String idPhong) {
        this.idPhong = idPhong;
    }

    public Date getThoiGianNhan() {
        return thoiGianNhan;
    }

    public void setThoiGianNhan(Date thoiGianNhan) {
        this.thoiGianNhan = thoiGianNhan;
    }

    public Date getThoiGianTra() {
        return thoiGianTra;
    }

    public void setThoiGianTra(Date thoiGianTra) {
        this.thoiGianTra = thoiGianTra;
    }

    public int getSoLuongPhong() {
        return soLuongPhong;
    }

    public void setSoLuongPhong(int soLuongPhong) {
        this.soLuongPhong = soLuongPhong;
    }

    public String getIdDiscount() {
        return idDiscount;
    }

    public void setIdDiscount(String idDiscount) {
        this.idDiscount = idDiscount;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(double thanhTien) {
        this.thanhTien = thanhTien;
    }

    public String getPhuongThucThanhToan() {
        return phuongThucThanhToan;
    }

    public void setPhuongThucThanhToan(String phuongThucThanhToan) {
        this.phuongThucThanhToan = phuongThucThanhToan;
    }
}
