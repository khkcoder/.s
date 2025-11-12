SOLID Refactoring - OrderProcessor (Java console)
================================================

Overview:
- Demonstrates full SOLID refactor of a monolithic OrderProcessor into multiple classes and interfaces.
- SRP: separated Validator, PriceCalculator, Repository, Notifier, Logger, and Processors.
- OCP: OrderProcessorFactory + concrete processors (Digital/Physical) allow extension without modifying core.
- LSP: DigitalOrderProcessor and PhysicalOrderProcessor extend OrderProcessor and can be substituted where IOrderProcessor is expected.
- ISP: small interfaces (IValidatable, IPriceCalculable, ISavable, INotifiable, ILogger).
- DIP: OrderProcessor depends on interfaces injected via constructors.

Build & Run:
1. Compile all files:
   javac com/example/solid/**/*.java com/example/solid/*.java
2. Run demo:
   java com.example.solid.SolidDemo

Expected output shows validation, price calculation, saving (to orders_storage.txt), notifications, and logging,
along with processor-specific behavior like granting digital access and scheduling shipment.
