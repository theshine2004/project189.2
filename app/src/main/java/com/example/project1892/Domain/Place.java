package com.example.project1892.Domain;

import java.util.List;

public class Place {
    private String id;
    private String idBeach;
    private List<String> images;
    private String loaiPlace;
    private String tenPlace;
    private String diaChi;
    private float danhGia;
    private String moTa;
    private int soLuongGiuong;
    private int tongSoPhong;
    private int soLuongPhongConLai;
    private boolean wifi;
    private boolean guide;

    public Place() {
    }

    public Place(String id, String idBeach, List<String> images, String loaiPlace, String tenPlace, String diaChi, float danhGia, String moTa, int soLuongGiuong, int tongSoPhong, int soLuongPhongConLai, boolean wifi, boolean guide) {
        this.id = id;
        this.idBeach = idBeach;
        this.images = images;
        this.loaiPlace = loaiPlace;
        this.tenPlace = tenPlace;
        this.diaChi = diaChi;
        this.danhGia = danhGia;
        this.moTa = moTa;
        this.soLuongGiuong = soLuongGiuong;
        this.tongSoPhong = tongSoPhong;
        this.soLuongPhongConLai = soLuongPhongConLai;
        this.wifi = wifi;
        this.guide = guide;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdBeach() {
        return idBeach;
    }

    public void setIdBeach(String idBeach) {
        this.idBeach = idBeach;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public String getLoaiPlace() {
        return loaiPlace;
    }

    public void setLoaiPlace(String loaiPlace) {
        this.loaiPlace = loaiPlace;
    }

    public String getTenPlace() {
        return tenPlace;
    }

    public void setTenPlace(String tenPlace) {
        this.tenPlace = tenPlace;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public float getDanhGia() {
        return danhGia;
    }

    public void setDanhGia(float danhGia) {
        this.danhGia = danhGia;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public int getSoLuongGiuong() {
        return soLuongGiuong;
    }

    public void setSoLuongGiuong(int soLuongGiuong) {
        this.soLuongGiuong = soLuongGiuong;
    }

    public int getTongSoPhong() {
        return tongSoPhong;
    }

    public void setTongSoPhong(int tongSoPhong) {
        this.tongSoPhong = tongSoPhong;
    }

    public int getSoLuongPhongConLai() {
        return soLuongPhongConLai;
    }

    public void setSoLuongPhongConLai(int soLuongPhongConLai) {
        this.soLuongPhongConLai = soLuongPhongConLai;
    }

    public boolean isWifi() {
        return wifi;
    }

    public void setWifi(boolean wifi) {
        this.wifi = wifi;
    }

    public boolean isGuide() {
        return guide;
    }

    public void setGuide(boolean guide) {
        this.guide = guide;
    }
}
