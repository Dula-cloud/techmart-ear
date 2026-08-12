<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Shopping Cart - TechMart</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-[#0a0a0a] min-h-screen">
<!-- Navigation -->
<nav class="bg-[#1a1a1a] border-b border-[#2a2a2a] px-6 py-4">
    <div class="container mx-auto flex justify-between items-center">
        <a href="${pageContext.request.contextPath}/index.jsp" class="text-2xl font-bold text-gray-200">TechMart</a>
        <div class="flex items-center space-x-6">
            <a href="${pageContext.request.contextPath}/products"
               class="text-gray-400 hover:text-gray-200 transition">Products</a>
            <a href="${pageContext.request.contextPath}/cart"
               class="text-gray-200 transition font-bold">Cart</a>
        </div>
    </div>
</nav>

<!-- Main Content -->
<div class="container mx-auto px-4 py-8">
    <h1 class="text-3xl font-bold text-gray-200 mb-8">Shopping Cart</h1>

    <div class="bg-[#1a1a1a] rounded-xl border border-[#2a2a2a] p-6 space-y-4">
        <c:choose>
            <c:when test="${not empty cartItems}">
                <table class="w-full text-left text-gray-400">
                    <thead>
                        <tr class="border-b border-[#2a2a2a]">
                            <th class="py-2">Product</th>
                            <th class="py-2">Price</th>
                            <th class="py-2">Qty</th>
                            <th class="py-2">Subtotal</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${cartItems}" var="item">
                            <tr class="border-b border-[#2a2a2a]">
                                <td class="py-4 text-gray-200">${item.product.title}</td>
                                <td class="py-4">$${item.product.price}</td>
                                <td class="py-4">${item.quantity}</td>
                                <td class="py-4">$${item.subTotal}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div class="flex justify-between items-center mt-6">
                    <span class="text-2xl font-bold text-gray-200">Total: $${cartTotal}</span>
                    <button onclick="checkout()"
                            class="bg-green-600 hover:bg-green-500 text-white font-semibold py-3 px-8 rounded-lg transition-all duration-200">
                        Checkout
                    </button>
                </div>
            </c:when>
            <c:otherwise>
                <p class="text-gray-500 text-center py-8">Your cart is empty.</p>
                <div class="text-center">
                    <a href="${pageContext.request.contextPath}/products"
                       class="inline-block bg-gray-700 hover:bg-gray-600 text-white px-6 py-2 rounded-lg transition">
                        Browse Products
                    </a>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<script src="${pageContext.request.contextPath}/assets/script.js"></script>
</body>
</html>
