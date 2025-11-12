package com.example.calculator;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * CalculatorController - receives requests from the view (JSP),
 * sets values on the CalculatorModel, calls the appropriate operation,
 * and forwards back to the JSP for display.
 */
@WebServlet(name = "CalculatorController", urlPatterns = {"/CalculatorController"})
public class CalculatorController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward to JSP for initial view
        request.getRequestDispatcher("/calculator.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String num1Str = request.getParameter("number1");
        String num2Str = request.getParameter("number2");
        String operation = request.getParameter("operation");

        CalculatorModel model = new CalculatorModel();

        // Parse numbers safely
        double n1 = 0.0;
        double n2 = 0.0;
        String parseError = null;
        try {
            if (num1Str != null && !num1Str.trim().isEmpty()) {
                n1 = Double.parseDouble(num1Str.trim());
            } else {
                parseError = "Please enter the first number.";
            }
        } catch (NumberFormatException e) {
            parseError = "Invalid first number.";
        }
        try {
            if (num2Str != null && !num2Str.trim().isEmpty()) {
                n2 = Double.parseDouble(num2Str.trim());
            } else {
                if (parseError == null) parseError = "Please enter the second number.";
            }
        } catch (NumberFormatException e) {
            if (parseError == null) parseError = "Invalid second number.";
            else parseError += " Invalid second number.";
        }

        model.setNumber1(n1);
        model.setNumber2(n2);

        if (parseError != null) {
            model = new CalculatorModel();
            model.setResult(parseError);
        } else {
            if (operation == null) {
                model.setResult("No operation selected.");
            } else {
                switch (operation) {
                    case "add":
                        model.add();
                        break;
                    case "subtract":
                        model.subtract();
                        break;
                    case "multiply":
                        model.multiply();
                        break;
                    case "divide":
                        model.divide();
                        break;
                    default:
                        model.setResult("Unknown operation.");
                }
            }
        }

        // Put model into request scope and forward back to view
        request.setAttribute("calculatorModel", model);
        request.getRequestDispatcher("/calculator.jsp").forward(request, response);
    }
}
