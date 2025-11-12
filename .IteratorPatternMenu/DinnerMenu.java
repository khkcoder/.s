import java.util.LinkedList;

public class DinnerMenu implements Menu {
    private LinkedList<MenuItem> menuItems;

    public DinnerMenu() {
        menuItems = new LinkedList<>();
        addItem("Biryani", "Spicy rice with chicken", 200);
        addItem("Dal Tadka", "Lentils with Indian spices", 100);
    }

    public void addItem(String name, String description, double price) {
        menuItems.add(new MenuItem(name, description, price));
    }

    public Iterator createIterator() {
        return new DinnerMenuIterator(menuItems);
    }
}