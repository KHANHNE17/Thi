package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.SanPham;
import java.sql.Date;

public class SanPhamDAO {
    Connection conn;
    PreparedStatement ps;
    ResultSet rs;

    public ArrayList<SanPham> getTop6KhuyenMai() {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "SELECT TOP 6 * FROM SanPham WHERE KhuyenMai IS NOT NULL AND KhuyenMai != '' ORDER BY DonGia ASC";
        conn = new DbContext().getConnection();
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new SanPham(
                    rs.getInt("MaSP"), 
                    rs.getString("TenSP"), 
                    rs.getDouble("DonGia"), 
                    rs.getString("Hinh"),
                    rs.getInt("Maloai"),
                    rs.getDate("NgayCapNhat"),
                    rs.getString("KhuyenMai")
                ));
            }
        } catch (Exception ex) {
            System.out.println("Loi:" + ex.toString());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return ds;
    }    
    
    public ArrayList<SanPham> getByMaLoai(int maLoai) {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE Maloai = ?";
        conn = new DbContext().getConnection();
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, maLoai);
            rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new SanPham(
                    rs.getInt("MaSP"), 
                    rs.getString("TenSP"), 
                    rs.getDouble("DonGia"), 
                    rs.getString("Hinh"),
                    rs.getInt("Maloai"),
                    rs.getDate("NgayCapNhat"),
                    rs.getString("KhuyenMai")
                ));
            }
        } catch (Exception ex) {
            System.out.println("Loi:" + ex.toString());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return ds;
    }
    
    public static void main(String[] args) {
        SanPhamDAO sDao = new SanPhamDAO();
        for(SanPham s:sDao.getByMaLoai(2))
        {
            System.out.println(s);
        }
    }
}