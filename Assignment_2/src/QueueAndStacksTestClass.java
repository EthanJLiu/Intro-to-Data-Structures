public class QueueAndStacksTestClass {
    public static void main(String[] args) {

        //Queued stack:
        QueuedStack<Integer> qs = new QueuedStack<>();

        qs.push(1);
        qs.push(2);
        qs.push(3);
        qs.push(4);

        //System.out.println(qs.peek());
        qs.pop();
       // System.out.println(qs.peek());
        qs.push(45);
        //System.out.println(qs.peek());

        //Stackified Queue:
        StackifiedQueue<Integer> sq = new StackifiedQueue<>();
        sq.add(1);
        sq.add(2);
        sq.add(3);
        sq.add(4);
        sq.add(5);

        System.out.println(sq.peek());
        System.out.println(sq.poll());
        System.out.println(sq.peek());
        
        while(!sq.isEmpty()){
            sq.poll();
        }

        System.out.println(sq.isEmpty());
        sq.add(45);
        System.out.println(sq.peek());
    }


}
