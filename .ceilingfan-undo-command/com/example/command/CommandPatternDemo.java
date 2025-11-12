package com.example.command;

public class CommandPatternDemo {
    public static void main(String[] args) {
        RemoteControlWithUndo remote = new RemoteControlWithUndo();

        CeilingFan livingRoomFan = new CeilingFan("Living Room");

        CeilingFanHighCommand livingRoomHigh = new CeilingFanHighCommand(livingRoomFan);
        CeilingFanMediumCommand livingRoomMedium = new CeilingFanMediumCommand(livingRoomFan);
        CeilingFanLowCommand livingRoomLow = new CeilingFanLowCommand(livingRoomFan);
        CeilingFanOffCommand livingRoomOff = new CeilingFanOffCommand(livingRoomFan);

        remote.setCommand(0, livingRoomHigh, livingRoomOff);
        remote.setCommand(1, livingRoomMedium, livingRoomOff);
        remote.setCommand(2, livingRoomLow, livingRoomOff);

        System.out.println(remote);

        // Simulate button presses
        remote.onButtonWasPushed(0); // high
        remote.offButtonWasPushed(0); // off
        remote.undoButtonWasPushed(); // should restore HIGH

        remote.onButtonWasPushed(1); // medium
        remote.undoButtonWasPushed(); // should restore previous (off)

        remote.onButtonWasPushed(2); // low
        remote.undoButtonWasPushed(); // undo low -> off

        // complex: change from high -> medium, then undo goes back to high
        remote.onButtonWasPushed(0); // high
        remote.onButtonWasPushed(1); // medium (prev stored as high)
        remote.undoButtonWasPushed(); // should go back to high
    }
}
