package practice23.task1;

public class ArrayQueueModule {
    private static Object[] elements = new Object[5];
    private static int head;
    private static int size;

    private ArrayQueueModule() {
    }

    public static void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null в очередь.");
        }
        if (size == elements.length) {
            Object[] bigger = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                bigger[i] = elements[(head + i) % elements.length];
            }
            elements = bigger;
            head = 0;
        }
        elements[(head + size) % elements.length] = element;
        size++;
    }

    public static Object element() {
        checkNotEmpty();
        return elements[head];
    }

    public static Object dequeue() {
        checkNotEmpty();
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    public static void clear() {
        elements = new Object[5];
        head = 0;
        size = 0;
    }

    private static void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста.");
        }
    }
}
