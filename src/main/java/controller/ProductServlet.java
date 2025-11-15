package controller;

import dao.TheLoaiDAO;
import dao.SanPhamDAO;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.TheLoai;
import model.SanPham;

@WebServlet(name = "ProductServlet", urlPatterns = {"/san-pham"})
public class ProductServlet extends HttpServlet {
    
    private final int MA_LOAI_MAC_DINH = 1; 

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        TheLoaiDAO tlDAO = new TheLoaiDAO();
        SanPhamDAO sDAO = new SanPhamDAO();
        
        String maLoaiParam = request.getParameter("maloai");
        int maLoai = MA_LOAI_MAC_DINH;
        
        if (maLoaiParam != null && !maLoaiParam.isEmpty()) {
            try {
                maLoai = Integer.parseInt(maLoaiParam);
            } catch (NumberFormatException e) {
            }
        }
        
        ArrayList<TheLoai> dsTheLoai = tlDAO.getAll();
        ArrayList<SanPham> dsSanPham = sDAO.getByMaLoai(maLoai);
        
        // Lấy thông tin thống kê theo yêu cầu đề bài
        String tenLoaiHienThi = tlDAO.getTenLoaiById(maLoai);
        int soLuongSanPham = dsSanPham.size();
        
        request.setAttribute("dsTheLoai", dsTheLoai);
        request.setAttribute("dsSanPham", dsSanPham);
        request.setAttribute("tenLoaiHienThi", tenLoaiHienThi);
        request.setAttribute("soLuongSanPham", soLuongSanPham);
        request.setAttribute("maLoaiDangChon", maLoai);

        request.getRequestDispatcher("product.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Product Servlet";
    }
}