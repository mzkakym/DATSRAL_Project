public class MyList<T> {
    private static final int DEFAULT_CAPACITY = 10;

    private Object[] data;
    private int size;

    public MyList() {
        this.data = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public void add(T item) {
        if (size == data.length) {
            grow();
        }
        data[size] = item;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) data[index];
    }

    public void set(int index, T item) {
        checkIndex(index);
        data[index] = item;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // True if an equal item is already in the list
    public boolean contains(T item) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(item)) {
                return true;
            }
        }
        return false;
    }

    // Reverses the list in place
    public void reverse() {
        for (int i = 0, j = size - 1; i < j; i++, j--) {
            Object temp = data[i];
            data[i] = data[j];
            data[j] = temp;
        }
    }

    // Insertion sort in natural order (only integer and strings)
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void insertionSort() {
        for (int i = 1; i < size; i++) {
            Object key = data[i];
            int j = i - 1;
            while (j >= 0 && ((Comparable) data[j]).compareTo(key) > 0) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + ", size " + size);
        }
    }

    private void grow() {
        Object[] bigger = new Object[data.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[i];
        }
        data = bigger;
    }
}
