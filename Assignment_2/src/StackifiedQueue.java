import java.util.Stack;

public class StackifiedQueue<T> {
    Stack<T> s1;
    Stack<T> s2;

    public StackifiedQueue() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    public boolean add(T element) {
        s1.add(element);
        return true;
    }

    public T poll() {
        if(s1.isEmpty())
            return null;
        //Add all items in s1 to s2 so that the bottome(first) element in s1 becomes the top of s2
        while(!s1.isEmpty())
            s2.add(s1.pop());
        
        //remove and store the top of s2
        T removedItem = s2.pop();

        //add items back to s2 to maintain order
        while(!s2.isEmpty())
            s1.add(s2.pop());

        return removedItem;
    }

    public T peek() {
        //same as poll() except not removing
        while(!s1.isEmpty())
            s2.add(s1.pop());
        
        T item = s2.peek();

        while(!s2.isEmpty())
            s1.add(s2.pop());

        return item;
    }

    public boolean isEmpty() {
        return(s1.isEmpty());
    }

}



