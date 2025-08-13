//Ethan Liu
//Referenced class slides

public class BinarySearchTree {
    
    private class Node {
        Node right;
        Node left;
        int key;

        public Node(int key) {
            right = null;
            left = null;
            this.key = key;
        }
    }

    private Node root;

    public BinarySearchTree(){
        root = null;
    }

    public Node getRoot() {
        return root;
    }

    public void insert(int k){
        Node parent = null;
        Node trav = root;

        while(trav != null) {
            parent = trav;
            if(trav.key < k) {
                trav = trav.right;
            } else if(trav.key > k) {
                trav = trav.left;
            } else
                return;
        }

        if (parent == null)
            root = new Node(k);
        else if(parent.key < k)
            parent.right = new Node(k);
        else 
            parent.left = new Node(k);
    }

    public void createTree(int[] values) {
        for (int value : values)
            insert(value);
    }

    public boolean search(int k) {
        return searchHelper(root, k);
    }
    private boolean searchHelper(Node root, int k) {
        if(root == null)
            return false;
        else if(root.key < k)
            return searchHelper(root.right, k);
        else if(root.key>k)
            return searchHelper(root.left, k);
        else 
            return true;
    }

    public Node delete(int k) {
        Node parent = null;
        Node trav = root;
        //searches for the node we want to delete
        while(trav != null && trav.key != k) {
            parent = trav;
            if(trav.key < k)
                trav = trav.right;
            else
                trav = trav.left;
        }

        //trav == null means the key is not in the tree
        if(trav == null)
            return null;
        else {
            Node dataToDelete = trav;
            deleteNode(trav, parent);//does the actual deletion
            return dataToDelete;
        }
    
    }

    private void deleteNode(Node nodeToDelete, Node parent) {
        //Case 1 and 2:
        if(nodeToDelete.left == null || nodeToDelete.right == null) {
            Node toDeleteChild = null;
            if(nodeToDelete.left == null) //the child remains null if toDelete's children are both null
                toDeleteChild = nodeToDelete.right;
            else 
                toDeleteChild = nodeToDelete.left;
            
            if(nodeToDelete == root) //set the root equal its child
                root = toDeleteChild;
            //set the left child of the parent equal to toDeleteChild if toDelete is to the left of the parent
            else if(nodeToDelete.key < parent.key) 
                parent.left = toDeleteChild;
            //set the right child of the parent equal to toDeleteChild if toDelete is to the right of the parent
            else
                parent.right = toDeleteChild;
        } else {
            Node replacementNode = nodeToDelete.right;
            Node replacementParent = nodeToDelete;
            //find the smallest key value in toDelete's right subtree
            while (replacementNode.left != null) {
                replacementParent = replacementNode;
                replacementNode = replacementNode.left;   
            }

            //set toDelete to its replacements
            nodeToDelete.key = replacementNode.key;
    
            
            //delete using case 1 or case 2
            deleteNode(replacementNode, replacementParent);
        }
    } 

    public int findMax() {
        Node trav = root;
        while(trav.right != null)
            trav = trav.right;
        return trav.key;
    }

    public int findMin() {
        Node trav = root.left;
        while(trav.left != null)
            trav = trav.left;
        return trav.key;
    }

    public int height(Node root) {
        if (root == null)
            return -1;
        if (root.left == null && root.right == null) {
            return 0;
        } else {
            return Math.max(height(root.left), height(root.right)) + 1;
        }
    }

    public void inOrderTraversal(Node root) {
        if(root == null)
            return;

        inOrderTraversal(root.left);
        System.out.print(root.key + " ");
        inOrderTraversal(root.right);
    }

    public void preOrderTraversal(Node root) {
        if(root == null)
            return;
        System.out.print(root.key + " ");
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    public void postOrderTraversal(Node root) {
        if(root == null)
            return;
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.print(root.key + " ");
    }

}
