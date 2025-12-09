<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <title>Tinh Tế Đà Lạt - Food Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    
    <style>
        /* Tùy chỉnh màu sắc theo hình */
        .bg-green-custom { background-color: #28a745; } /* Màu xanh lá */
        .text-green-custom { color: #1e7e34; }
        
        /* Banner Style */
        .hero-banner {
            background-image: url('images/banner-tra.jpg'); /* Thay bằng ảnh nền trà của bạn */
            background-size: cover;
            background-position: center;
            height: 500px;
            position: relative;
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            text-shadow: 2px 2px 4px rgba(0,0,0,0.5);
        }
        
        .navbar-brand img { height: 50px; }
        .quote-box {
            background: rgba(255, 255, 255, 0.7); /* Nền trắng mờ */
            padding: 30px;
            border-radius: 10px;
            color: #1e7e34;
            text-align: center;
            max-width: 600px;
        }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-light bg-white py-3 shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold text-success" href="#">
            <i class="fas fa-leaf"></i> TINH TẾ ĐÀ LẠT
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav mx-auto">
                <li class="nav-item"><a class="nav-link active" href="home">TRANG CHỦ</a></li>
                <li class="nav-item"><a class="nav-link" href="#">GIỚI THIỆU</a></li>
                <li class="nav-item"><a class="nav-link" href="#">SẢN PHẨM</a></li>
                <li class="nav-item"><a class="nav-link" href="#">LIÊN HỆ</a></li>
            </ul>
            <div class="d-flex align-items-center">
                <a href="cart.jsp" class="btn btn-outline-success me-2 position-relative">
                    <i class="fas fa-shopping-cart"></i>
                    <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                        ${sessionScope.cart.size() > 0 ? sessionScope.cart.size() : 0}
                    </span>
                </a>
                
                <c:if test="${sessionScope.acc == null}">
                    <a href="login.jsp" class="btn btn-success">Đăng nhập</a>
                </c:if>
                <c:if test="${sessionScope.acc != null}">
                    <span class="me-2">Chào, ${sessionScope.acc.username}</span>
                    <a href="logout" class="btn btn-sm btn-outline-danger">Thoát</a>
                </c:if>
            </div>
        </div>
    </div>
</nav>

<section class="hero-banner">
    <div class="quote-box">
        <h2 class="fst-italic">"Có rất nhiều thơ và tình cảm tốt đẹp trong một bình trà."</h2>
        <p class="text-end fw-bold mt-2">- R.W Emerson</p>
    </div>
</section>

<div class="container my-5">
    <h3 class="text-center text-green-custom mb-4">DANH TRÀ MỌI MIỀN</h3>
    <div class="row">
        <c:forEach items="${listP}" var="o">
            <div class="col-md-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <img src="${o.imageURL}" class="card-img-top" alt="${o.productName}" style="height: 200px; object-fit: cover;">
                    <div class="card-body text-center">
                        <h5 class="card-title">${o.productName}</h5>
                        <p class="card-text text-danger fw-bold">${o.price} đ</p>
                        <a href="add-to-cart?id=${o.id}" class="btn btn-success w-100">Thêm vào giỏ</a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>