package practice23.task1;

public class ArrayQueueADT {
    private Object[] elements = new Object[5];
    private int head;
    private int size;

    public static void enqueue(ArrayQueueADT queue, Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null в очередь.");
        }
        if (queue.size == queue.elements.length) {
            Object[] bigger = new Object[queue.elements.length * 2];
            for (int i = 0; i < queue.size; i++) {
                bigger[i] = queue.elements[(queue.head + i) % queue.elements.length];
            }
            queue.elements = bigger;
            queue.head = 0;
        }
        queue.elements[(queue.head + queue.size) % queue.elements.length] = element;
        queue.size++;
    }

    public static Object element(ArrayQueueADT queue) {
        checkNotEmpty(queue);
        return queue.elements[queue.head];
    }

    public static Object dequeue(ArrayQueueADT queue) {
        checkNotEmpty(queue);
        Object result = queue.elements[queue.head];
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return result;
    }

    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }

    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }

    public static void clear(ArrayQueueADT queue) {
        queue.elements = new Object[5];
        queue.head = 0;
        queue.size = 0;
    }

    private static void checkNotEmpty(ArrayQueueADT queue) {
        if (isEmpty(queue)) {
            throw new IllegalStateException("Очередь пуста.");
        }
    }
}
