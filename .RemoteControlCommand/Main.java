public class Main {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Light livingRoomLight = new Light();
        Fan ceilingFan = new Fan();

        Command lightOn = new LightOnCommand(livingRoomLight);
        Command lightOff = new LightOffCommand(livingRoomLight);
        Command fanOn = new FanOnCommand(ceilingFan);
        Command fanOff = new FanOffCommand(ceilingFan);

        System.out.println("---- Testing Light ----");
        remote.setCommand(lightOn);
        remote.pressButton();
        remote.pressUndo();

        System.out.println("---- Testing Fan ----");
        remote.setCommand(fanOn);
        remote.pressButton();
        remote.pressUndo();
    }
}