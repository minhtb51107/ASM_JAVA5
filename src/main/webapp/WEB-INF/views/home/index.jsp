<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="row mt-3">
    <c:forEach var="p" items="${products}">
        <div class="col-sm-6 col-md-4 col-lg-3 mb-4">
            <div class="card h-100">
                <a href="/product/detail/${p.id}">
                    <img class="card-img-top" src="/images/${p.image}" alt="${p.name}" style="height: 200px; object-fit: cover;">
                </a>
                <div class="card-body">
                    <h5 class="card-title">
                        <a href="/product/detail/${p.id}" class="text-decoration-none">${p.name}</a>
                    </h5>
                    <h6 class="card-subtitle mb-2 text-muted">
                        <fmt:formatNumber value="${p.price}" type="currency" currencySymbol="₫" />
                    </h6>
                </div>
                <div class="card-footer text-center">
                    <a href="/cart/add/${p.id}" class="btn btn-primary btn-sm">Thêm vào giỏ</a>
                </div>
            </div>
        </div>
    </c:forEach>
</div>