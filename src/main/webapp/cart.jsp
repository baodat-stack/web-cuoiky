<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Giỏ hàng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <h2>Giỏ hàng của bạn</h2>
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Sản phẩm</th>
                    <th>Giá</th>
                    <th>Số lượng</th>
                    <th>Thành tiền</th>
                    <th>Hành động</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${sessionScope.cart}" var="i">
                    <tr>
                        <td>${i.product.productName} <br> <img src="${i.product.imageURL}" width="50"></td>
                        <td>${i.price}</td>
                        <td>${i.quantity}</td>
                        <td>${i.price * i.quantity}</td>
                        <td><a href="remove-cart?id=${i.product.id}" class="btn btn-danger btn-sm">Xóa</a></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <h4 class="text-end">Tổng cộng: ${sessionScope.totalMoney} đ</h4>
        <div class="text-end">
            <a href="home" class="btn btn-secondary">Tiếp tục mua</a>
            <a href="checkout" class="btn btn-success">Thanh toán ngay</a>
        </div>
    </div>
</body>
</html>