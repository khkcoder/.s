class SoldOutState implements GumballState {
    private GumballMachine gumballMachine;
    public SoldOutState(GumballMachine gumballMachine) { this.gumballMachine = gumballMachine; }
    public void insertQuarter() { System.out.println("You can’t insert a quarter, the machine is sold out."); }
    public void removeQuarter() { System.out.println("You can’t remove, you haven’t inserted a quarter yet."); }
    public void turnCrank() { System.out.println("You turned, but there are no gumballs."); }
    public void dispense() { System.out.println("No gumball dispensed."); }
}