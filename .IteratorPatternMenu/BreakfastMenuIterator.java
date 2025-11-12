import java.util.ArrayList;

public class BreakfastMenuIterator implements Iterator {
    private ArrayList<MenuItem> items;
    private int position = 0;

    public BreakfastMenuIterator(ArrayList<MenuItem> items) {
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