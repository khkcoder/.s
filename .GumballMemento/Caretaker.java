public class Caretaker {
    private GumballMemento savedMemento;
    public void saveMemento(GumballMemento memento) { this.savedMemento = memento; }
    public GumballMemento getSavedMemento() { return savedMemento; }
}