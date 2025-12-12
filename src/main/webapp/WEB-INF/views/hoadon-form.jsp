<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thêm hóa đơn mới</title>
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
        
        .alert {
            padding: 12px 20px;
            margin-bottom: 20px;
            border-radius: 4px;
        }
        
        .alert-error {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        label {
            display: block;
            margin-bottom: 8px;
            color: #495057;
            font-weight: bold;
        }
        
        select, input {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
        }
        
        select:focus, input:focus {
            outline: none;
            border-color: #007bff;
        }
        
        .product-section {
            border: 1px solid #ddd;
            padding: 20px;
            margin-bottom: 20px;
            border-radius: 4px;
            background-color: #f8f9fa;
        }
        
        .product-item {
            display: grid;
            grid-template-columns: 2fr 1fr;
            gap: 15px;
            margin-bottom: 15px;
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
        
        .btn-success {
            background-color: #28a745;
            color: white;
            margin-bottom: 15px;
        }
        
        .btn-success:hover {
            background-color: #218838;
        }
        
        .actions {
            margin-top: 30px;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Thêm hóa đơn mới</h1>
        
        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>
        
        <form method="post" action="${pageContext.request.contextPath}/hoadon/create">
            <div class="form-group">
                <label for="maKH">Khách hàng: <span style="color: red;">*</span></label>
                <select name="maKH" id="maKH" required>
                    <option value="">-- Chọn khách hàng --</option>
                    <c:forEach var="kh" items="${khachHangList}">
                        <option value="${kh.maKH}">${kh.tenKH}</option>
                    </c:forEach>
                </select>
            </div>
            
            <div class="form-group">
                <label for="maNV">Nhân viên: <span style="color: red;">*</span></label>
                <select name="maNV" id="maNV" required>
                    <option value="">-- Chọn nhân viên --</option>
                    <c:forEach var="nv" items="${nhanVienList}">
                        <option value="${nv.maNV}">${nv.tenNV}</option>
                    </c:forEach>
                </select>
            </div>
            
            <div class="form-group">
                <label for="phuongThucThanhToan">Phương thức thanh toán: <span style="color: red;">*</span></label>
                <select name="phuongThucThanhToan" id="phuongThucThanhToan" required>
                    <option value="">-- Chọn phương thức --</option>
                    <option value="Tiền mặt">Tiền mặt</option>
                    <option value="Chuyển khoản">Chuyển khoản</option>
                    <option value="Thẻ tín dụng">Thẻ tín dụng</option>
                </select>
            </div>
            
            <div class="product-section">
                <h3 style="margin-bottom: 15px;">Sản phẩm</h3>
                <div id="productContainer">
                    <div class="product-item">
                        <div class="form-group">
                            <label>Tên sản phẩm:</label>
                            <select name="tenSanPham" class="product-select" required>
                                <option value="">-- Chọn sản phẩm --</option>
                                <c:forEach var="sp" items="${sanPhamList}">
                                    <option value="${sp.maSP}">${sp.tenSP} (Còn: ${sp.soLuong})</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group">
                            <label>Số lượng:</label>
                            <input type="number" name="soLuong" min="1" value="1" required>
                        </div>
                    </div>
                </div>
                <button type="button" class="btn btn-success" onclick="addProduct()">+ Thêm sản phẩm</button>
            </div>
            
            <div class="actions">
                <button type="submit" class="btn btn-primary">Lưu hóa đơn</button>
                <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">Hủy</a>
            </div>
        </form>
    </div>
    
    <script>
        function addProduct() {
            var container = document.getElementById('productContainer');
            var productItem = document.createElement('div');
            productItem.className = 'product-item';
            productItem.innerHTML = `
                <div class="form-group">
                    <label>Tên sản phẩm:</label>
                    <select name="tenSanPham" class="product-select">
                        <option value="">-- Chọn sản phẩm --</option>
                        <c:forEach var="sp" items="${sanPhamList}">
                            <option value="${sp.maSP}">${sp.tenSP} (Còn: ${sp.soLuong})</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="form-group">
                    <label>Số lượng:</label>
                    <input type="number" name="soLuong" min="1" value="1">
                </div>
            `;
            container.appendChild(productItem);
        }
        
        // Xóa các dòng sản phẩm trống trước khi submit
        document.addEventListener('DOMContentLoaded', function() {
            document.querySelector('form').addEventListener('submit', function(e) {
                var productItems = document.querySelectorAll('.product-item');
                var hasValidProduct = false;
                
                productItems.forEach(function(item) {
                    var select = item.querySelector('select[name="tenSanPham"]');
                    var input = item.querySelector('input[name="soLuong"]');
                    
                    // Nếu không chọn sản phẩm hoặc số lượng = 0, xóa khỏi form
                    if (!select.value || !input.value || parseInt(input.value) <= 0) {
                        item.remove();
                    } else {
                        hasValidProduct = true;
                    }
                });
                
                // Nếu không có sản phẩm hợp lệ nào, ngăn submit
                if (!hasValidProduct) {
                    e.preventDefault();
                    alert('Vui lòng chọn ít nhất 1 sản phẩm!');
                    return false;
                }
            });
        });
    </script>
</body>
</html>
