public class IntegerNode {

    private int data;
    private IntegerNode next;

    public IntegerNode(int num) {
        data = num;
        next = null;
    }

    public IntegerNode getNext() {
        return next;
    }

    public int getData() {
        return data;
    }

    public void setNext(IntegerNode nextNode) {
        next = nextNode;
    }

    public void setData(int newData) {
        data = newData;
    }
}
