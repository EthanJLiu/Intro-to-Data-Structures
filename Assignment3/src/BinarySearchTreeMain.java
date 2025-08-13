public class BinarySearchTreeMain {
    public static void main(String[] args) {

        //Test Case 1:
        BinarySearchTree treeOne = new BinarySearchTree();

        treeOne.insert(64);
        treeOne.insert(56);
        treeOne.insert(78);
        treeOne.insert(90);
        treeOne.insert(20);
        treeOne.insert(20);
        treeOne.insert(32);
        treeOne.insert(54);
        treeOne.insert(12);
        
        
        System.out.println("In Order traversal:");
        treeOne.inOrderTraversal(treeOne.getRoot());
        System.out.println("");

        System.out.println("Preorder traversal:");
        treeOne.preOrderTraversal(treeOne.getRoot());
        System.out.println("");
       
        System.out.println("Postorder traversal:");
        treeOne.postOrderTraversal(treeOne.getRoot());
        System.out.println("");


        //Test Case 2:
        BinarySearchTree treeTwo = new BinarySearchTree();

        int[] values = {64, 56, 78, 90, 20, 32, 54, 12};
        treeTwo.createTree(values);
        System.out.println("");
        treeTwo.inOrderTraversal(treeTwo.getRoot());

        //Test Case 3:
        System.out.println(" ");
        System.out.println(treeTwo.search(90));
        System.out.println(treeTwo.search(100));

        //Test Case 4:

        treeTwo.delete(64);
        treeTwo.inOrderTraversal(treeTwo.getRoot());

        System.out.println(" ");
        treeTwo.delete(32);
        treeTwo.inOrderTraversal(treeTwo.getRoot());
        System.out.println(" ");

        //does nothing
        treeTwo.delete(64);
        treeTwo.inOrderTraversal(treeTwo.getRoot());
        System.out.println(" ");

        treeTwo.delete(12);
        treeTwo.inOrderTraversal(treeTwo.getRoot());
        System.out.println(" ");

        //Test Case 5:
        
        System.out.println("The max value is: " + treeOne.findMax());
        System.out.println("The min value is: " + treeOne.findMin());

        //Test case 6:
        System.out.println("The height is: " + treeOne.height(treeOne.getRoot()));
        BinarySearchTree treeThree = new BinarySearchTree();
        int[] nums = {6,5,4,3,2,1};
        treeThree.createTree(nums);
        System.out.println("The height is: " + treeThree.height(treeThree.getRoot()));

    }   

}
