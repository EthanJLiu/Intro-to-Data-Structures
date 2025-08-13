import java.util.Queue;
import java.util.EmptyStackException;
import java.util.LinkedList;

public class QueuedStack<T> {
    
    Queue<T> q;
    public QueuedStack() {
        q = new LinkedList<>();
    }

    public T push(T element) {
        //store length of queue before element is added
        int length = q.size();
        q.add(element);
        //take everything out of the queue and add it back to bring new element to the front of the queue.
        for(int i = 0; i < length; i++){
            q.add(q.remove());
        }
        return element;
    }

    public T pop() {
        if(q.isEmpty()) 
            throw new EmptyStackException();
        T e = q.remove();
        return e;
    }

    public T peek() {
        if(q.isEmpty()) 
            throw new EmptyStackException();
        return q.peek();
    }

    public boolean isEmpty() {
        return(q.isEmpty());
    }
}
