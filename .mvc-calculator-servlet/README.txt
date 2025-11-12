MVC Calculator - Servlet + JSP
==============================

Project structure (compatible with a standard WAR layout):
  mvc-calculator-servlet/
  ├─ src/main/java/com/example/calculator/CalculatorModel.java
  ├─ src/main/java/com/example/calculator/CalculatorController.java
  ├─ src/main/webapp/calculator.jsp
  └─ src/main/webapp/WEB-INF/web.xml

How to run:
1. Import this project into Eclipse as an 'Existing Maven' or 'Dynamic Web Project' OR
   simply build a WAR containing the files under src/main/webapp as the webapp root and 
   compiled classes under WEB-INF/classes (or use Maven).
2. Deploy the WAR to Apache Tomcat 8+ and start the server.
3. Access: http://localhost:8080/<context-path>/calculator.jsp  (or the root if deployed as ROOT)

Notes:
- The Controller is implemented as a servlet (CalculatorController). It uses request attributes
  to pass the CalculatorModel back to the JSP view.
- The CalculatorModel strictly contains data and operations and has no UI logic (separation of concerns).
- Division by zero and invalid number input are handled and shown as error messages in the result.
