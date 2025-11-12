public class Main {
    public static void main(String[] args) {
        GumballMachine machine = new GumballMachine(3);
        Caretaker caretaker = new Caretaker();
        machine.insertQuarter();
        machine.turnCrank();
        caretaker.saveMemento(machine.saveToMemento());
        machine.insertQuarter();
        machine.turnCrank();
        machine.restoreFromMemento(caretaker.getSavedMemento());
    }
}