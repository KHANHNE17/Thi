package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.TheLoai;

public class TheLoaiDAO {

    public ArrayList<TheLoai> getAll() {
        ArrayList<TheLoai> ds = new ArrayList<>();
        String sql = "SELECT Maloai, TenLoai FROM TheLoai";
        
        try (Connection conn = new DbContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ds.add(new TheLoai(rs.getInt("Maloai"), rs.getString("TenLoai")));
            }
        } catch (Exception ex) {
            System.out.println("Loi getAll TheLoai: " + ex.toString());
        }
        return ds;
    }
    
    public String getTenLoaiById(int maLoai) {
        String tenLoai = "Không xác định";
        String sql = "SELECT TenLoai FROM TheLoai WHERE Maloai = ?";
        
        try (Connection conn = new DbContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, maLoai);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    tenLoai = rs.getString("TenLoai");
                }
            }
        } catch (Exception ex) {
            System.out.println("Loi getTenLoaiById: " + ex.toString());
        }
        return tenLoai;
    }
}