public class LLTestClass {
    public static void main(String[] args) {

        IntegerNode str = new IntegerNode(1);
        IntegerNode str2 = new IntegerNode(2);
        IntegerNode str3 = new IntegerNode(3);
        IntegerNode str4 = new IntegerNode(4);
        IntegerNode str5 = new IntegerNode(5);
        
        str.setNext(str2);
        str2.setNext(str3);
        str3.setNext(str4);
        str4.setNext(str5);

        IntegerNode trav = str;
        // while (trav != null) {
        //     System.out.println(trav.getData());
        //     trav = trav.getNext();
        // }

        NumLinkedList LL = new NumLinkedList(str);
       // System.out.println(LL.getSize());
        LL.add(6);
        // System.out.println(LL.getSize());
        // System.out.println(LL.isSorted());
        LL.add(4);
        // System.out.println(LL.isSorted());
        // System.out.println();
        LL.reverse();
        // trav = LL.getHead();
        // while (trav != null) {
        //     System.out.println(trav.getData());
        //     trav = trav.getNext();
        // }

        NumLinkedList list1 = new NumLinkedList(null);
        list1.add(3);
        list1.add(3);
        list1.add(4);
        list1.add(7);
        list1.add(8);
        list1.add(9);
        list1.add(5000);

        NumLinkedList list2 = new NumLinkedList(null);
        list2.add(2);
        list2.add(3);
        list2.add(6);
        list2.add(10);
        list2.add(11);
        list2.add(12);
        list2.add(150);
        list2.add(12222);
        //list2.add(1233);
      
        // NumLinkedList list3 = NumLinkedList.duplicate(list1);
        // trav = list3.getHead();
        // while (trav != null) {
        //     System.out.println(trav.getData());
        //     trav = trav.getNext();
        // }
        
        NumLinkedList mergedList = NumLinkedList.merge(list1, list2);
        trav = mergedList.getHead();
        while(trav != null) {
            System.out.println(trav.getData());
            trav = trav.getNext();

        }
    }

}
