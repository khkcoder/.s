import java.util.LinkedList;

public class DinnerMenuIterator implements Iterator {
    private LinkedList<MenuItem> items;
    private int position = 0;

    public DinnerMenuIterator(LinkedList<MenuItem> items) {
        this.items = items;
    }

    public boolean hasNext() {
        return position < items.size();
    }

    public Object next() {
        MenuItem item = items.get(position);
        position++;
        return item;
    }
}