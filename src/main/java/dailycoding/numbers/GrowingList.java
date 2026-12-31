package dailycoding.numbers;

import java.util.Arrays;
import java.util.Objects;

/** A list built by hand, to see what ArrayList does inside: an array that is replaced by a larger one when full. */
public final class GrowingList<T> {

    private static final int FIRST_CAPACITY = 4;

    private Object[] items = new Object[FIRST_CAPACITY];
    private int size;

    public void add(T item) {
        if (size == items.length) {
            items = Arrays.copyOf(items, items.length * 2);
        }
        items[size] = item;
        size++;
    }

    // Java can't make an array of T. Only add() fills the array, and it takes only T, so this cast is safe.
    @SuppressWarnings("unchecked")
    public T get(int index) {
        return (T) items[Objects.checkIndex(index, size)];
    }

    public T remove(int index) {
        T removed = get(index);
        System.arraycopy(items, index + 1, items, index, size - index - 1);
        size--;
        // Without this, the list would keep an object in memory that nobody can reach any more.
        items[size] = null;
        return removed;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(items, size));
    }
}
