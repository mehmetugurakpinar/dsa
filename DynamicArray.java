public class DynamicArray<T> {
    private Object[] data;
    private int size;
    private int capacity;

    public DynamicArray() {
        capacity = 2;
        data = new Object[capacity];
        size = 0;
    }

    public void add(T element) {
        if (size == capacity) {
            resize();
        }

        data[size++] = element;
    }

    public void add(int index, T element) {
        if (!isValid(index)) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (size == capacity) {
            resize();
        }
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = element;
        size++;

    }

    private void resize() {
        capacity *= 2;
        Object[] newData = new Object[capacity];

        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }

        data = newData;
        System.out.println("Resized to capacity: " + capacity);
    }

    public T get(int index) {
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        return (T) data[index];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void printAll() {
        for (int i = 0; i < size; i++) {
            System.out.println(data[i]);
        }
    }

    public boolean isValid(int index) {
        return index < size && index >= 0;
    }

    public T remove(int index) {
        if (!isValid(index)) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        T removedElement = (T) data[index];

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;

        return removedElement;
    }

    public static void main(String[] args) {
        DynamicArray<Integer> arr = new DynamicArray<>();
        arr.add(10);
        arr.add(20);

        assertEqual(10, arr.get(0), "get index 0");
        assertEqual(20, arr.get(1), "get index 1");
        assertEqual(2, arr.size(), "size after 2 adds");

        assertThrows(() -> arr.get(-1), "negative index");
        assertThrows(() -> arr.get(99), "out of bounds");
    }

    private static void assertEqual(Object expected, Object actual, String testName) {
        if (!expected.equals(actual)) {
            System.out.println("FAIL [" + testName + "] → expected: " + expected + ", got: " + actual);
        } else {
            System.out.println("PASS [" + testName + "]");
        }
    }

    private static void assertThrows(Runnable action, String testName) {
        try {
            action.run();
            System.out.println("FAIL [" + testName + "] → exception beklendi ama fırlatılmadı");
        } catch (Exception e) {
            System.out.println("PASS [" + testName + "]");
        }
    }
}
