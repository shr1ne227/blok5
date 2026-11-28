package practice23;

public abstract class AbstractQueue implements Queue {
    protected int size;

    @Override
    public void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null в очередь.");
        }
        enqueueImpl(element);
        size++;
    }

    @Override
    public Object element() {
        checkNotEmpty();
        return elementImpl();
    }

    @Override
    public Object dequeue() {
        checkNotEmpty();
        Object result = elementImpl();
        dequeueImpl();
        size--;
        return result;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        clearImpl();
        size = 0;
    }

    private void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста.");
        }
    }

    protected abstract void enqueueImpl(Object element);
    protected abstract Object elementImpl();
    protected abstract void dequeueImpl();
    protected abstract void clearImpl();
}
