public class LunchMenu implements Menu {
    private MenuItem[] items;
    private int numberOfItems = 0;
    private static final int MAX_ITEMS = 5;

    public LunchMenu() {
        items = new MenuItem[MAX_ITEMS];
        addItem("Veg Thali", "Full meal with rice, curry and roti", 120);
        addItem("Paneer Butter Masala", "Creamy paneer dish", 150);
    }

    public void addItem(String name, String description, double price) {
        if (numberOfItems >= MAX_ITEMS) {
            System.out.println("Menu full! Can't add item.");
        } else {
            items[numberOfItems++] = new MenuItem(name, description, price);
        }
    }

    public Iterator createIterator() {
        return new LunchMenuIterator(items);
    }
}