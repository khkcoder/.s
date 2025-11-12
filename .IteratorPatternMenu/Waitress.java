public class Waitress {
    private Menu breakfastMenu;
    private Menu lunchMenu;
    private Menu dinnerMenu;

    public Waitress(Menu breakfastMenu, Menu lunchMenu, Menu dinnerMenu) {
        this.breakfastMenu = breakfastMenu;
        this.lunchMenu = lunchMenu;
        this.dinnerMenu = dinnerMenu;
    }

    public void printMenu() {
        System.out.println("----- BREAKFAST MENU -----");
        printMenu(breakfastMenu.createIterator());

        System.out.println("----- LUNCH MENU -----");
        printMenu(lunchMenu.createIterator());

        System.out.println("----- DINNER MENU -----");
        printMenu(dinnerMenu.createIterator());
    }

    private void printMenu(Iterator iterator) {
        while (iterator.hasNext()) {
            MenuItem item = (MenuItem) iterator.next();
            System.out.println(item.getName() + " - " + item.getDescription() + " : ₹" + item.getPrice());
        }
    }
}