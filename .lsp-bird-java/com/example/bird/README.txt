Liskov Substitution Principle (LSP) Example - Java

Structure:
-----------
- Bird.java          -> Abstract base class for all birds
- FlyingBird.java    -> Extends Bird and adds fly() method for flying birds
- Sparrow.java       -> Example of a flying bird
- Penguin.java       -> Non-flying bird, does not extend FlyingBird
- LSPDemo.java       -> Demonstrates LSP-compliant design

How to Run:
------------
1. Open terminal or command prompt.
2. Compile the project:
   javac com/example/bird/*.java
3. Run the demo:
   java com.example.bird.LSPDemo

Expected Output:
-----------------
I am a Sparrow named Jack
Jack is flying high in the sky!
I am a Penguin named Penny, and I cannot fly!
Penny is swimming in the cold ocean!
