<%-- /web/shared/category_menu.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="list-group">
    <a href="#" class="list-group-item list-group-item-action active">Category</a>
    <c:forEach var="tl" items="${requestScope.dsTheLoai}">
        <a href="san-pham?maloai=${tl.maloai}" 
           class="list-group-item list-group-item-action ${tl.maloai == requestScope.maLoaiDangChon ? 'active' : ''}">
            ${tl.tenloai}
        </a>
    </c:forEach>
</div>