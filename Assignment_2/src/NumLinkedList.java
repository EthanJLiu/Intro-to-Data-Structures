public class NumLinkedList {
    private IntegerNode head;
    private int length;

    public NumLinkedList(IntegerNode node){
        head = node;
        IntegerNode trav = head;
        length = 0;
        while(trav != null) {
            length += 1;
            trav = trav.getNext();
        }
    }

    public IntegerNode getHead() {
        return head;
    }

    public int getSize(){
        return length;
    }
    
    public void add(int num) {
        if(head == null){
            head = new IntegerNode(num);

        } else {
            IntegerNode trav = head;
            while(trav.getNext() != null) {
                trav = trav.getNext();
            }
            trav.setNext(new IntegerNode(num));
        }
        
        length += 1;
    }

    public boolean isSorted() {
        IntegerNode trav = head;
        if(head == null) {
            return true;
        }
        while(trav.getNext() != null)  {
            if (trav.getData() > trav.getNext().getData()) {
                return false;
            }
            trav = trav.getNext();
        }
        return true;
    }

    public void reverse() {
        if (head == null || head.getNext() == null)
            return;
        IntegerNode current = head;
        IntegerNode prev = null;
        IntegerNode next;
        while(current != null) {
            next = current.getNext();
            current.setNext(prev);
            prev = current;
            current = next;
            
        }
        head = prev;
    }

    public static NumLinkedList merge(NumLinkedList list1, NumLinkedList list2) {
        NumLinkedList mergedList = new NumLinkedList(null);
        if(list1.isSorted() && list2.isSorted()) {
            IntegerNode trav1 = list1.head;
            IntegerNode trav2 = list2.head;

            while (trav1 != null && trav2 != null) {
                if(trav1.getData()>trav2.getData()) {
                    mergedList.add(trav2.getData());
                    trav2 = trav2.getNext();
                } else {
                    mergedList.add(trav1.getData());
                    trav1 = trav1.getNext();
                }
            } 
            //traverse to the last node of the merged list
            IntegerNode mergedListTrav = mergedList.head;
            while (mergedListTrav.getNext() != null) 
                mergedListTrav = mergedListTrav.getNext();
            //add the the remaining nodes of the list that was not fully traversed to the end of merged lists
            if(trav1 == null) 
                mergedListTrav.setNext(trav2);
            else 
                mergedListTrav.setNext(trav1);
            
            return mergedList;
           
        } else {
            mergedList.head = list1.head;
            IntegerNode trav = mergedList.head;

            while(trav.getNext() != null) {
                trav = trav.getNext();
            }

            trav.setNext(list2.head);
            return mergedList;
        }
    }

    public static NumLinkedList duplicate(NumLinkedList list) {
        return new NumLinkedList(duplicateHelper(list.head));
    }

    private static IntegerNode duplicateHelper(IntegerNode node) {
        if(node == null) {
            return null;
        } else {
            IntegerNode copy = new IntegerNode(node.getData());
            copy.setNext(duplicateHelper(node.getNext()));
            return copy;
        }
    }
}   