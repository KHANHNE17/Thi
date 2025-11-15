package model;

import java.sql.Date;

public class SanPham {
    private int maSP;
    private String tenSP;
    private double donGia;
    private String hinh;
    private int maLoai;
    private Date ngayCapNhat;
    private String khuyenMai;
    
    private TheLoai theLoai;

    public SanPham() {
    }

    public SanPham(int maSP, String tenSP, double donGia, TheLoai theLoai) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = donGia;
        this.theLoai = theLoai;
    }

    public SanPham(int maSP, String tenSP, double donGia, String hinh, int maLoai, Date ngayCapNhat, String khuyenMai) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = donGia;
        this.hinh = hinh;
        this.maLoai = maLoai;
        this.ngayCapNhat = ngayCapNhat;
        this.khuyenMai = khuyenMai;
        this.theLoai = null; 
    }

    public int getMaSP() {
        return maSP;
    }

    public void setMaSP(int maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public String getHinh() {
        return hinh;
    }

    public void setHinh(String hinh) {
        this.hinh = hinh;
    }

    public int getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(int maLoai) {
        this.maLoai = maLoai;
    }

    public Date getNgayCapNhat() {
        return ngayCapNhat;
    }

    public void setNgayCapNhat(Date ngayCapNhat) {
        this.ngayCapNhat = ngayCapNhat;
    }

    public String getKhuyenMai() {
        return khuyenMai;
    }

    public void setKhuyenMai(String khuyenMai) {
        this.khuyenMai = khuyenMai;
    }

    public TheLoai getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(TheLoai theLoai) {
        this.theLoai = theLoai;
    }

    @Override
    public String toString() {
        return "SanPham{" + 
               "maSP=" + maSP + 
               ", tenSP='" + tenSP + '\'' +
               ", donGia=" + donGia +
               ", hinh='" + hinh + '\'' +
               ", maLoai=" + (theLoai != null ? theLoai.getTenloai() : maLoai) + 
               ", ngayCapNhat=" + ngayCapNhat +
               ", khuyenMai='" + khuyenMai + '\'' +
               '}';
    }
}