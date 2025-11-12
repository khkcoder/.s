import java.util.ArrayList;

public class BreakfastMenu implements Menu {
    private ArrayList<MenuItem> menuItems;

    public BreakfastMenu() {
        menuItems = new ArrayList<>();
        addItem("Pancakes", "Delicious pancakes with syrup", 50);
        addItem("Omelette", "Egg omelette with toast", 40);
    }

    public void addItem(String name, String description, double price) {
        menuItems.add(new MenuItem(name, description, price));
    }

    public Iterator createIterator() {
        return new BreakfastMenuIterator(menuItems);
    }
}