package com.example.calculator;

/**
 * CalculatorModel - holds operands and result and performs operations.
 * This class contains no UI code and does not depend on HTTP/JSP.
 */
public class CalculatorModel {
    private double number1;
    private double number2;
    private String result; // store result as string to include error messages

    public CalculatorModel() {
        this.number1 = 0;
        this.number2 = 0;
        this.result = "";
    }

    public double getNumber1() {
        return number1;
    }

    public void setNumber1(double number1) {
        this.number1 = number1;
    }

    public double getNumber2() {
        return number2;
    }

    public void setNumber2(double number2) {
        this.number2 = number2;
    }

    public String getResult() {
        return result;
    }

    private void setResult(String result) {
        this.result = result;
    }

    // Operations: methods take no external args, operate on stored numbers and update result.
    public void add() {
        double r = number1 + number2;
        setResult(Double.toString(r));
    }

    public void subtract() {
        double r = number1 - number2;
        setResult(Double.toString(r));
    }

    public void multiply() {
        double r = number1 * number2;
        setResult(Double.toString(r));
    }

    public void divide() {
        if (number2 == 0) {
            setResult("Error: Division by zero");
        } else {
            double r = number1 / number2;
            setResult(Double.toString(r));
        }
    }
}
