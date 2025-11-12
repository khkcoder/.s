<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.calculator.CalculatorModel" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>MVC Calculator (Servlet + JSP)</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 40px; }
        .calculator { max-width: 420px; margin: auto; border: 1px solid #ddd; padding: 20px; border-radius: 8px; }
        input[type=text] { width: 100%; padding: 8px; margin: 6px 0; box-sizing: border-box; }
        .ops { display: flex; gap: 8px; margin-top: 8px; }
        .ops button { flex: 1; padding: 10px; }
        .result { margin-top: 16px; font-weight: bold; }
    </style>
</head>
<body>
<div class="calculator">
    <h2>MVC Calculator</h2>
    <form action="CalculatorController" method="post">
        <label>Number 1:</label>
        <input type="text" name="number1" value="<%= request.getParameter("number1") != null ? request.getParameter("number1") : "" %>"/>
        <label>Number 2:</label>
        <input type="text" name="number2" value="<%= request.getParameter("number2") != null ? request.getParameter("number2") : "" %>"/>
        <div class="ops">
            <button type="submit" name="operation" value="add">+</button>
            <button type="submit" name="operation" value="subtract">-</button>
            <button type="submit" name="operation" value="multiply">*</button>
            <button type="submit" name="operation" value="divide">/</button>
        </div>
    </form>

    <div class="result">
        <% 
            CalculatorModel m = (CalculatorModel) request.getAttribute("calculatorModel");
            if (m != null) {
        %>
            Result: <%= m.getResult() %>
        <% } else { %>
            Result: --
        <% } %>
    </div>
</div>
</body>
</html>
