public class GumballMachine {
    private GumballState noQuarterState;
    private GumballState hasQuarterState;
    private GumballState soldState;
    private GumballState soldOutState;

    private GumballState currentState;
    private int count = 0;

    public GumballMachine(int count) {
        noQuarterState = new NoQuarterState(this);
        hasQuarterState = new HasQuarterState(this);
        soldState = new SoldState(this);
        soldOutState = new SoldOutState(this);

        this.count = count;
        if (count > 0) {
            currentState = noQuarterState;
        } else {
            currentState = soldOutState;
        }
    }

    public void insertQuarter() { currentState.insertQuarter(); }
    public void removeQuarter() { currentState.removeQuarter(); }
    public void turnCrank() {
        currentState.turnCrank();
        currentState.dispense();
    }

    void setState(GumballState state) { currentState = state; }
    void releaseBall() {
        if (count > 0) {
            System.out.println("A gumball comes rolling out...");
            count--;
        }
    }

    public int getCount() { return count; }
    public GumballState getNoQuarterState() { return noQuarterState; }
    public GumballState getHasQuarterState() { return hasQuarterState; }
    public GumballState getSoldState() { return soldState; }
    public GumballState getSoldOutState() { return soldOutState; }

    public GumballMemento saveToMemento() { return new GumballMemento(count); }
    public void restoreFromMemento(GumballMemento memento) {
        this.count = memento.getCount();
        if (count > 0)
            setState(noQuarterState);
        else
            setState(soldOutState);
        System.out.println("State restored! Gumball count: " + count);
    }
}