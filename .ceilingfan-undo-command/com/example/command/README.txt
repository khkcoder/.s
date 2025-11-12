Command Pattern with Undo - Ceiling Fan Example (Java)
=====================================================

Structure:
- Command.java                 -> Command interface with execute() and undo()
- CeilingFan.java              -> Receiver: the ceiling fan with speed states
- CeilingFanHighCommand.java   -> Concrete command: set fan to HIGH (stores previous state)
- CeilingFanMediumCommand.java -> Concrete command: set fan to MEDIUM
- CeilingFanLowCommand.java    -> Concrete command: set fan to LOW
- CeilingFanOffCommand.java    -> Concrete command: turn fan OFF
- NoCommand.java               -> Null object for empty slots
- RemoteControlWithUndo.java   -> Invoker with undo capability
- CommandPatternDemo.java      -> Demo showing usage and undo behavior

How to Compile & Run:
1. Compile:
   javac com/example/command/*.java
2. Run:
   java com.example.command.CommandPatternDemo

What to expect:
- Various fan speed changes printed
- Undo restores previous speed (including from OFF back to previous speeds)
