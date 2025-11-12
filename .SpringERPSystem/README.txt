Spring ERP System (Simplified)
==============================

This is a simplified ERP system built with Spring Boot illustrating:

- Inventory management (products with stock)
- Sales processing (creates sales and reduces stock)
- Finance transactions (records sales as transactions)

How to run:
1. mvn spring-boot:run
2. APIs:
   - POST  /api/inventory/products             -> add product (JSON body)
   - GET   /api/inventory/products             -> list products
   - PUT   /api/inventory/products/{id}/stock?delta= - update stock
   - POST  /api/sales/create?productId=...&quantity=... -> create sale
   - POST  /api/finance/transactions           -> record transaction (JSON)
   - GET   /api/finance/transactions           -> list transactions

Notes:
- Uses in-memory H2 database; access console at /h2-console
- This is a starting point: add authentication, validation, DTOs, error handling as needed.
