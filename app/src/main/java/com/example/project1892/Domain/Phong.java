package com.example.project1892.Domain;

public class Phong {
    private String idPhong;
    private String idPlace;
    private String loaiPhong;
    private double giaPhong;

    public Phong() {
    }

    public Phong(String idPhong, String idPlace, String loaiPhong, double giaPhong) {
        this.idPhong = idPhong;
        this.idPlace = idPlace;
        this.loaiPhong = loaiPhong;
        this.giaPhong = giaPhong;
    }

    public String getIdPhong() {
        return idPhong;
    }

    public void setIdPhong(String idPhong) {
        this.idPhong = idPhong;
    }

    public String getIdPlace() {
        return idPlace;
    }

    public void setIdPlace(String idPlace) {
        this.idPlace = idPlace;
    }

    public String getLoaiPhong() {
        return loaiPhong;
    }

    public void setLoaiPhong(String loaiPhong) {
        this.loaiPhong = loaiPhong;
    }

    public double getGiaPhong() {
        return giaPhong;
    }

    public void setGiaPhong(double giaPhong) {
        this.giaPhong = giaPhong;
    }
}
