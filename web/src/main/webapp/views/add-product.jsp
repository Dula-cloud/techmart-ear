<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Product - TechMart</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-[#0a0a0a] min-h-screen">
<!-- Navigation -->
<nav class="bg-[#1a1a1a] border-b border-[#2a2a2a] px-6 py-4">
    <div class="container mx-auto flex justify-between items-center">
        <a href="${pageContext.request.contextPath}/index.jsp" class="text-2xl font-bold text-gray-200">TechMart</a>
        <div class="flex items-center space-x-6">
            <span class="text-gray-400">Welcome, ${sessionScope.user.firstName}</span>
            <a href="${pageContext.request.contextPath}/products"
               class="text-gray-400 hover:text-gray-200 transition">Products</a>
            <a href="${pageContext.request.contextPath}/logout"
               class="text-gray-400 hover:text-gray-200 transition">Logout</a>
        </div>
    </div>
</nav>

<!-- Main Content -->
<div class="container mx-auto px-4 py-8">
    <div class="max-w-2xl mx-auto">
        <h1 class="text-3xl font-bold text-gray-200 mb-8">Add New Product</h1>

        <div class="bg-[#1a1a1a] rounded-xl border border-[#2a2a2a] p-6 space-y-4">
            <div>
                <label for="title" class="block text-sm font-medium text-gray-400 mb-1">Product Title</label>
                <input type="text" id="title" name="title" required
                       class="w-full px-4 py-2 bg-[#0d0d0d] border border-[#2a2a2a] rounded-lg focus:ring-2 focus:ring-gray-600 focus:border-transparent outline-none transition text-gray-200 placeholder-gray-600"
                       placeholder="Enter product title">
            </div>

            <div>
                <label for="description" class="block text-sm font-medium text-gray-400 mb-1">Description</label>
                <textarea id="description" name="description" rows="4" required
                          class="w-full px-4 py-2 bg-[#0d0d0d] border border-[#2a2a2a] rounded-lg focus:ring-2 focus:ring-gray-600 focus:border-transparent outline-none transition text-gray-200 placeholder-gray-600 resize-y"
                          placeholder="Enter product description"></textarea>
            </div>

            <div>
                <label for="price" class="block text-sm font-medium text-gray-400 mb-1">Price ($)</label>
                <input type="number" id="price" name="price" required step="0.01" min="0"
                       class="w-full px-4 py-2 bg-[#0d0d0d] border border-[#2a2a2a] rounded-lg focus:ring-2 focus:ring-gray-600 focus:border-transparent outline-none transition text-gray-200 placeholder-gray-600"
                       placeholder="0.00">
            </div>

            <div>
                <label for="qty" class="block text-sm font-medium text-gray-400 mb-1">Quantity</label>
                <input type="number" id="qty" name="qty" required min="0"
                       class="w-full px-4 py-2 bg-[#0d0d0d] border border-[#2a2a2a] rounded-lg focus:ring-2 focus:ring-gray-600 focus:border-transparent outline-none transition text-gray-200 placeholder-gray-600"
                       placeholder="0">
            </div>

            <div class="flex space-x-4 pt-4">
                <button onclick="addProduct()"
                        class="flex-1 bg-gray-700 hover:bg-gray-600 text-white font-semibold py-3 px-4 rounded-lg transition-all duration-200">
                    Add Product
                </button>
                <a href="${pageContext.request.contextPath}/products"
                   class="flex-1 bg-transparent border border-[#2a2a2a] hover:border-gray-600 text-gray-400 hover:text-gray-200 text-center py-3 px-4 rounded-lg transition">
                    Cancel
                </a>
            </div>
        </div>
    </div>
</div>

<script src="${pageContext.request.contextPath}/assets/script.js"></script>
</body>
</html>