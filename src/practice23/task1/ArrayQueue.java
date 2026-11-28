package practice23.task1;

import practice23.AbstractQueue;

public class ArrayQueue extends AbstractQueue {
    private Object[] elements = new Object[5];
    private int head;

    @Override
    protected void enqueueImpl(Object element) {
        if (size == elements.length) {
            Object[] bigger = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                bigger[i] = elements[(head + i) % elements.length];
            }
            elements = bigger;
            head = 0;
        }
        elements[(head + size) % elements.length] = element;
    }

    @Override
    protected Object elementImpl() {
        return elements[head];
    }

    @Override
    protected void dequeueImpl() {
        elements[head] = null;
        head = (head + 1) % elements.length;
    }

    @Override
    protected void clearImpl() {
        elements = new Object[5];
        head = 0;
    }
}
