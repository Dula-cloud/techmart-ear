<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TechMart - Home</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-[#0a0a0a] min-h-screen">
<!-- Navigation -->
<nav class="bg-[#1a1a1a] border-b border-[#2a2a2a] px-6 py-4">
    <div class="container mx-auto flex justify-between items-center">
        <a href="${pageContext.request.contextPath}/index.jsp" class="text-2xl font-bold text-gray-200">TechMart</a>
        <div class="flex items-center space-x-4">
            <c:if test="${not empty sessionScope.user}">
                <span class="text-gray-400 text-sm">Welcome, ${sessionScope.user.firstName}</span>
                <a href="${pageContext.request.contextPath}/logout"
                   class="text-gray-400 hover:text-gray-200 transition text-sm">Logout</a>
            </c:if>
        </div>
    </div>
</nav>

<!-- Main Content -->
<div class="container mx-auto px-4 py-12">
    <div class="max-w-4xl mx-auto">
        <!-- Welcome Section -->
        <div class="text-center mb-12">
            <h1 class="text-5xl font-bold text-gray-200 mb-4">Welcome to TechMart</h1>
            <p class="text-gray-400 text-lg">Your one-stop shop for all things tech</p>

            <c:if test="${not empty sessionScope.user}">
                <p class="text-green-400 mt-2">✅ Logged in as ${sessionScope.user.email}</p>
            </c:if>
        </div>

        <!-- Quick Actions Grid -->
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
            <!-- Login Button -->
                <a href="${pageContext.request.contextPath}/login"
                   class="bg-[#1a1a1a] border border-[#2a2a2a] rounded-xl p-6 text-center hover:border-gray-600 transition group">
                    <div class="text-4xl mb-3">🔐</div>
                    <h3 class="text-gray-200 font-semibold text-lg group-hover:text-white transition">Login</h3>
                    <p class="text-gray-500 text-sm mt-1">Access your account</p>
                </a>

            <!-- Register Button -->
                <a href="${pageContext.request.contextPath}/register"
                   class="bg-[#1a1a1a] border border-[#2a2a2a] rounded-xl p-6 text-center hover:border-gray-600 transition group">
                    <div class="text-4xl mb-3">📝</div>
                    <h3 class="text-gray-200 font-semibold text-lg group-hover:text-white transition">Register</h3>
                    <p class="text-gray-500 text-sm mt-1">Create new account</p>
                </a>
            <!-- Product List Button -->
            <a href="${pageContext.request.contextPath}/products"
               class="bg-[#1a1a1a] border border-[#2a2a2a] rounded-xl p-6 text-center hover:border-gray-600 transition group">
                <div class="text-4xl mb-3">📦</div>
                <h3 class="text-gray-200 font-semibold text-lg group-hover:text-white transition">Product List</h3>
                <p class="text-gray-500 text-sm mt-1">View all products</p>
            </a>

            <!-- Add Product Button -->
                <a href="${pageContext.request.contextPath}/add-product"
                   class="bg-[#1a1a1a] border border-[#2a2a2a] rounded-xl p-6 text-center hover:border-gray-600 transition group">
                    <div class="text-4xl mb-3">➕</div>
                    <h3 class="text-gray-200 font-semibold text-lg group-hover:text-white transition">Add Product</h3>
                    <p class="text-gray-500 text-sm mt-1">Add new product</p>
                </a>

        </div>

        <!-- Session Info (for demo purposes) -->
        <div class="mt-12 bg-[#1a1a1a] border border-[#2a2a2a] rounded-xl p-6">
            <h3 class="text-gray-400 text-sm font-medium mb-3">Session Status</h3>
            <div class="flex items-center space-x-4 text-sm">
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <span class="text-green-400">✅ Logged in</span>
                        <span class="text-gray-600">|</span>
                        <span class="text-gray-400">User: ${sessionScope.user.email}</span>
                        <span class="text-gray-600">|</span>
                    </c:when>
                    <c:otherwise>
                        <span class="text-red-400">❌ Not logged in</span>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <!-- Quick Stats -->
        <div class="mt-8 grid grid-cols-1 md:grid-cols-4 gap-4">
            <div class="bg-[#1a1a1a] border border-[#2a2a2a] rounded-lg p-4 text-center">
                <p class="text-gray-500 text-sm">Total Products</p>
                <p class="text-gray-200 text-2xl font-bold" id="statsTotalProducts">--</p>
            </div>
            <div class="bg-[#1a1a1a] border border-[#2a2a2a] rounded-lg p-4 text-center">
                <p class="text-gray-500 text-sm">Total Orders</p>
                <p class="text-gray-200 text-2xl font-bold" id="statsTotalOrders">--</p>
            </div>
            <div class="bg-[#1a1a1a] border border-[#2a2a2a] rounded-lg p-4 text-center">
                <p class="text-gray-500 text-sm">Total Users</p>
                <p class="text-gray-200 text-2xl font-bold" id="statsTotalUsers">--</p>
            </div>
            <div class="bg-[#1a1a1a] border border-[#2a2a2a] rounded-lg p-4 text-center">
                <p class="text-gray-500 text-sm">Last Async Notification</p>
                <p class="text-gray-200 text-xl font-bold" id="statsLastAsyncTime">--</p>
            </div>
        </div>
    </div>
</div>

<script src="${pageContext.request.contextPath}/assets/script.js"></script>
<script>
    document.addEventListener("DOMContentLoaded", function() {
        loadStats();
    });
</script>
</body>
</html>