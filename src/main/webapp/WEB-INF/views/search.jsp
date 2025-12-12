<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tìm kiếm hóa đơn</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            padding: 20px;
        }
        
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        
        h1 {
            color: #333;
            margin-bottom: 30px;
            text-align: center;
        }
        
        .search-form {
            background-color: #f8f9fa;
            padding: 25px;
            border-radius: 4px;
            margin-bottom: 30px;
        }
        
        .form-row {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
            margin-bottom: 20px;
        }
        
        .form-group {
            display: flex;
            flex-direction: column;
        }
        
        label {
            margin-bottom: 8px;
            color: #495057;
            font-weight: bold;
        }
        
        input {
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
        }
        
        input:focus {
            outline: none;
            border-color: #007bff;
        }
        
        .btn {
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            border: none;
            cursor: pointer;
            font-size: 14px;
            display: inline-block;
        }
        
        .btn-primary {
            background-color: #007bff;
            color: white;
        }
        
        .btn-primary:hover {
            background-color: #0056b3;
        }
        
        .btn-secondary {
            background-color: #6c757d;
            color: white;
            margin-left: 10px;
        }
        
        .btn-secondary:hover {
            background-color: #545b62;
        }
        
        .btn-info {
            background-color: #17a2b8;
            color: white;
        }
        
        .btn-info:hover {
            background-color: #117a8b;
        }
        
        .form-actions {
            text-align: center;
            margin-top: 20px;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        
        th {
            background-color: #f8f9fa;
            font-weight: bold;
            color: #495057;
        }
        
        tr:hover {
            background-color: #f8f9fa;
        }
        
        .no-data {
            text-align: center;
            padding: 40px;
            color: #6c757d;
        }
        
        .result-count {
            margin-bottom: 15px;
            color: #495057;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Tìm kiếm hóa đơn</h1>
        
        <form method="get" action="${pageContext.request.contextPath}/search/result" class="search-form">
            <div class="form-row">
                <div class="form-group">
                    <label for="tenKH">Tên khách hàng:</label>
                    <input type="text" name="tenKH" id="tenKH" value="${tenKH}" placeholder="Nhập tên khách hàng">
                </div>
                
                <div class="form-group">
                    <label for="tenNV">Tên nhân viên:</label>
                    <input type="text" name="tenNV" id="tenNV" value="${tenNV}" placeholder="Nhập tên nhân viên">
                </div>
                
                <div class="form-group">
                    <label for="ngayThanhToan">Ngày thanh toán:</label>
                    <input type="date" name="ngayThanhToan" id="ngayThanhToan" value="${ngayThanhToan}">
                </div>
            </div>
            
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Tìm kiếm</button>
                <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">Quay lại</a>
            </div>
        </form>
        
        <c:if test="${not empty hoaDonList}">
            <div class="result-count">
                Tìm thấy ${hoaDonList.size()} kết quả
            </div>
            
            <table>
                <thead>
                    <tr>
                        <th>Mã HD</th>
                        <th>Tên khách hàng</th>
                        <th>Tên nhân viên</th>
                        <th>Ngày thanh toán</th>
                        <th>Phương thức TT</th>
                        <th>Thao tác</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="hoaDon" items="${hoaDonList}">
                        <tr>
                            <td>${hoaDon.maHD}</td>
                            <td>${hoaDon.tenKH}</td>
                            <td>${hoaDon.tenNV}</td>
                            <td>
                                <fmt:formatDate value="${hoaDon.ngayThanhToan}" pattern="dd/MM/yyyy HH:mm" />
                            </td>
                            <td>${hoaDon.phuongThucThanhToan}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/hoadon/detail?maHD=${hoaDon.maHD}" 
                                   class="btn btn-info">Chi tiết</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
        
        <c:if test="${not empty param.tenKH or not empty param.tenNV or not empty param.ngayThanhToan}">
            <c:if test="${empty hoaDonList}">
                <div class="no-data">Không tìm thấy hóa đơn nào</div>
            </c:if>
        </c:if>
    </div>
</body>
</html>
