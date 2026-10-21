public interface I_Fila<T> {
    void enqueue(T item);
    T dequeue() throws EmptyListException;
    boolean isEmpty();
    void print();
}
