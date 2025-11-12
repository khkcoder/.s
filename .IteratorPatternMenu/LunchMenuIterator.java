public class LunchMenuIterator implements Iterator {
    private MenuItem[] items;
    private int position = 0;

    public LunchMenuIterator(MenuItem[] items) {
        this.items = items;
    }

    public boolean hasNext() {
        return position < items.length && items[position] != null;
    }

    public Object next() {
        MenuItem item = items[position];
        position++;
        return item;
    }
}