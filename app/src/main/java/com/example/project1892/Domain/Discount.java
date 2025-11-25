package com.example.project1892.Domain;

import java.util.Date;

public class Discount {
    private String id;
    private int soPhanTramDiscount;
    private String maGiamGia;
    private Date hanSuDung;
    private String idKhachHang;

    public Discount() {
    }

    public Discount(String id, int soPhanTramDiscount, String maGiamGia, Date hanSuDung, String idKhachHang) {
        this.id = id;
        this.soPhanTramDiscount = soPhanTramDiscount;
        this.maGiamGia = maGiamGia;
        this.hanSuDung = hanSuDung;
        this.idKhachHang = idKhachHang;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getSoPhanTramDiscount() {
        return soPhanTramDiscount;
    }

    public void setSoPhanTramDiscount(int soPhanTramDiscount) {
        this.soPhanTramDiscount = soPhanTramDiscount;
    }

    public String getMaGiamGia() {
        return maGiamGia;
    }

    public void setMaGiamGia(String maGiamGia) {
        this.maGiamGia = maGiamGia;
    }

    public Date getHanSuDung() {
        return hanSuDung;
    }

    public void setHanSuDung(Date hanSuDung) {
        this.hanSuDung = hanSuDung;
    }

    public String getIdKhachHang() {
        return idKhachHang;
    }

    public void setIdKhachHang(String idKhachHang) {
        this.idKhachHang = idKhachHang;
    }
}
