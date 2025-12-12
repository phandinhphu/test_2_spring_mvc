<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chi tiết hóa đơn</title>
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
            max-width: 900px;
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
        
        .info-section {
            background-color: #f8f9fa;
            padding: 20px;
            border-radius: 4px;
            margin-bottom: 30px;
        }
        
        .info-row {
            display: grid;
            grid-template-columns: 200px 1fr;
            margin-bottom: 12px;
        }
        
        .info-label {
            font-weight: bold;
            color: #495057;
        }
        
        h2 {
            color: #333;
            margin-bottom: 20px;
            font-size: 18px;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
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
        
        .text-right {
            text-align: right;
        }
        
        .total-section {
            background-color: #f8f9fa;
            padding: 20px;
            border-radius: 4px;
            text-align: right;
        }
        
        .total-amount {
            font-size: 24px;
            font-weight: bold;
            color: #28a745;
        }
        
        .btn {
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            border: none;
            cursor: pointer;
            font-size: 14px;
            display: inline-block;
            margin-top: 20px;
        }
        
        .btn-secondary {
            background-color: #6c757d;
            color: white;
        }
        
        .btn-secondary:hover {
            background-color: #545b62;
        }
        
        .actions {
            text-align: center;
            margin-top: 30px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Chi tiết hóa đơn</h1>
        
        <div class="info-section">
            <div class="info-row">
                <span class="info-label">Mã hóa đơn:</span>
                <span>${hoaDon.maHD}</span>
            </div>
            <div class="info-row">
                <span class="info-label">Khách hàng:</span>
                <span>${hoaDon.tenKH}</span>
            </div>
            <div class="info-row">
                <span class="info-label">Nhân viên:</span>
                <span>${hoaDon.tenNV}</span>
            </div>
            <div class="info-row">
                <span class="info-label">Ngày thanh toán:</span>
                <span><fmt:formatDate value="${hoaDon.ngayThanhToan}" pattern="dd/MM/yyyy HH:mm:ss" /></span>
            </div>
            <div class="info-row">
                <span class="info-label">Phương thức thanh toán:</span>
                <span>${hoaDon.phuongThucThanhToan}</span>
            </div>
        </div>
        
        <h2>Danh sách sản phẩm</h2>
        <table>
            <thead>
                <tr>
                    <th>Mã SP</th>
                    <th>Tên sản phẩm</th>
                    <th class="text-right">Đơn giá</th>
                    <th class="text-right">Số lượng</th>
                    <th class="text-right">Thành tiền</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="ct" items="${chiTietList}">
                    <tr>
                        <td>${ct.maSP}</td>
                        <td>${ct.tenSP}</td>
                        <td class="text-right">
                            <fmt:formatNumber value="${ct.giaBan}" type="number" groupingUsed="true" /> đ
                        </td>
                        <td class="text-right">${ct.soLuong}</td>
                        <td class="text-right">
                            <fmt:formatNumber value="${ct.thanhTien}" type="number" groupingUsed="true" /> đ
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        
        <div class="total-section">
            <div style="margin-bottom: 10px;">
                <strong>Tổng tiền:</strong>
            </div>
            <div class="total-amount">
                <fmt:formatNumber value="${tongTien}" type="number" groupingUsed="true" /> đ
            </div>
        </div>
        
        <div class="actions">
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">Quay lại</a>
        </div>
    </div>
</body>
</html>
