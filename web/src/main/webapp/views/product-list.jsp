<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Products - TechMart</title>
  <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-[#0a0a0a] min-h-screen">
<!-- Navigation -->
<nav class="bg-[#1a1a1a] border-b border-[#2a2a2a] px-6 py-4">
  <div class="container mx-auto flex justify-between items-center">
    <a href="${pageContext.request.contextPath}/index.jsp" class="text-2xl font-bold text-gray-200">TechMart</a>
    <div class="flex items-center space-x-6">
      <span class="text-gray-400">Welcome, ${sessionScope.user.firstName}</span>
      <a href="${pageContext.request.contextPath}/cart"
         class="text-gray-400 hover:text-gray-200 transition">Cart</a>
      <a href="${pageContext.request.contextPath}/add-product"
         class="text-gray-400 hover:text-gray-200 transition">Add Product</a>
      <a href="${pageContext.request.contextPath}/logout"
         class="text-gray-400 hover:text-gray-200 transition">Logout</a>
    </div>
  </div>
</nav>

<!-- Main Content -->
<div class="container mx-auto px-4 py-8">
  <div class="flex justify-between items-center mb-8">
    <h1 class="text-3xl font-bold text-gray-200">Our Products</h1>
    <a href="${pageContext.request.contextPath}/add-product"
       class="bg-gray-700 hover:bg-gray-600 text-white px-6 py-2 rounded-lg transition">
      + Add New Product
    </a>
  </div>

  <!-- Product Grid -->
  <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
    <c:forEach items="${products}" var="product">
      <div class="bg-[#1a1a1a] rounded-xl border border-[#2a2a2a] overflow-hidden hover:border-gray-600 transition">
        <div class="p-6">
          <h3 class="text-xl font-semibold text-gray-200 mb-2">${product.title}</h3>
          <p class="text-gray-400 text-sm mb-4 line-clamp-2">${product.description}</p>
          <div class="flex justify-between items-center">
            <span class="text-2xl font-bold text-green-400">$${product.price}</span>
            <span class="text-sm text-gray-500">Qty: ${product.qty}</span>
          </div>
          <div class="mt-4 flex space-x-3">
            <button onclick="addToCart('${product.id}', 1)"
               class="w-full bg-gray-700 hover:bg-gray-600 text-white text-center px-4 py-2 rounded-lg transition text-sm">
              Add to Cart
            </button>
          </div>
        </div>
      </div>
    </c:forEach>

    <!-- Empty State -->
    <c:if test="${empty products}">
      <div class="col-span-3 text-center py-12">
        <p class="text-gray-500 text-lg">No products found. Add your first product!</p>
      </div>
    </c:if>
  </div>
</div>
<script src="${pageContext.request.contextPath}/assets/script.js"></script>
</body>
</html>