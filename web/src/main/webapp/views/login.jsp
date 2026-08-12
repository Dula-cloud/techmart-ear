<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Login - E-Commerce</title>
  <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-[#0a0a0a] min-h-screen flex items-center justify-center p-4">
<div class="bg-[#1a1a1a] rounded-xl shadow-2xl p-8 w-full max-w-md border border-[#2a2a2a]">
  <h2 class="text-3xl font-bold text-center text-gray-200 mb-8">Welcome Back</h2>

  <div class="space-y-4">
    <div>
      <label for="email" class="block text-sm font-medium text-gray-400 mb-1">Email</label>
      <input type="text" id="email" name="email" required
             class="w-full px-4 py-2 bg-[#0d0d0d] border border-[#2a2a2a] rounded-lg focus:ring-2 focus:ring-gray-600 focus:border-transparent outline-none transition text-gray-200 placeholder-gray-600"
             placeholder="Enter your email">
    </div>

    <div>
      <label for="password" class="block text-sm font-medium text-gray-400 mb-1">Password</label>
      <input type="password" id="password" name="password" required
             class="w-full px-4 py-2 bg-[#0d0d0d] border border-[#2a2a2a] rounded-lg focus:ring-2 focus:ring-gray-600 focus:border-transparent outline-none transition text-gray-200 placeholder-gray-600"
             placeholder="Enter your password">
    </div>

    <button type="submit"
            onclick="login()"
            class="w-full bg-gray-700 hover:bg-gray-600 text-white font-semibold py-3 px-4 rounded-lg transition-all duration-200">
      Login
    </button>
  </div>

  <p class="text-center text-gray-500 mt-6">
    Don't have an account?
    <a href="${pageContext.request.contextPath}/register" class="text-gray-400 hover:text-gray-300 hover:underline transition">
      Register here
    </a>
  </p>
</div>

<script src="${pageContext.request.contextPath}/assets/script.js"></script>
</body>
</html>