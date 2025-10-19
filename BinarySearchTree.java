/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: Binarty Search Tree class
// Course: CS 400 Fall 2025
//
// Author: Ayush Patra
// Email: apatra8@wisc.edu
// Lecturer: Florian Heimerl
//
///////////////////////////////////////////////,////////////////////////////

import java.lang.NullPointerException;
/**
 * This class represents a binary search tree of any generic object that can be compared. They are
 * sorted based on how they compare with each other.
 * 
 * The class provides methods to insert objects, if it already contains a certain object, if is it
 * empty, check the size of the tree and clear the whole tree.
 * 
 */
@SuppressWarnings("unchecked")
public class BinarySearchTree <T extends Comparable<T>> implements SortedCollection<T> {

    
    protected BinaryNode<T> root; // Declare the root
    /**
     * Creates an empty Binary Search Tree with no nodes.
     */
    public BinarySearchTree(){
        this.root = null;
    }
    /**
     * Inserts a new element into the binary search tree.
     *
     * @param data the value to insert (must not be null)
     * @throws NullPointerException if the given data is null
     */
    @Override
    public void insert(T data) throws NullPointerException  {
        if (data == null) throw new NullPointerException();
        // If the tree is empty, the new node becomes the root
        if (root == null) {
            root = new BinaryNode<T>(data);
        } else {
            // Otherwise, create a new node and insert it recursively
            BinaryNode temp = new BinaryNode<T>(data);
            insertHelper(root, temp);
        }
    }
    
    /**
     * Recursive helper method for inserting a new node into the BST.
     * 
     * @param curr the current node being compared against
     * @param newNode the new node to insert into the tree
     */
    protected void insertHelper(BinaryNode<T> curr, BinaryNode<T> newNode){
        // If new node's value is less than or equal to the current node's value,
        // go to the left subtree
        if (newNode.getData().compareTo(curr.getData()) < 0) {
            if (curr.getLeft() == null) {
                // Insert as the left child if position is available
                curr.setLeft(newNode);
                curr.getLeft().setParent(curr); // maintain parent reference
            } else {
                // Otherwise, keep searching down the left subtree
                insertHelper(curr.getLeft(), newNode);
            }
        // If new node's value is greater than the current node's value,
        // go to the right subtree
        } else {
            if (curr.getRight() == null) {
                // Insert as the right child if position is available
                curr.setRight(newNode);
                curr.getRight().setParent(curr);  // maintain parent reference
            } else {
                // Otherwise, keep searching down the right subtree
                insertHelper(curr.getRight(), newNode);
            }
        }
    }
    /**
     * Checks whether the given data exists in the binary search tree.
     *
     * @param data the value to search for (must not be null)
     * @return true if the value is found, false otherwise
     * @throws NullPointerException if the given data is null
     */
    @Override
    public boolean contains(Comparable<T> data) throws NullPointerException{
        if (data == null) throw new NullPointerException();
        return containsHelper(root, data);
    }
    /**
     * Recursive helper method to check whether the given data exists in the tree.
     *
     * @param curr the current node being examined
     * @param data the value being searched for
     * @return true if the value is found, false otherwise
     */
    private boolean containsHelper (BinaryNode<T> curr, Comparable<T> data ){
        // Base case: if we reach a null node, the value does not exist in the tree
        if (curr == null) {
            return false;
        // If the data matches the current node's value, we found it
        } else if (data.compareTo(curr.getData()) == 0) {
            return true;
        // If the data is smaller, search the left subtree
        } else if (data.compareTo(curr.getData()) < 0) {
            return containsHelper(curr.getLeft(), data);
        // Otherwise, search the right subtree
        } else {
            return containsHelper(curr.getRight(), data);
        }
    }
    /**
     * Returns the total number of nodes in the binary tree.
     *
     * @return the size of the tree
     */
    @Override
    public int size(){
        return sizeHelper(root);
    }
    /**
     * Recursively counts the number of nodes in the subtree
     * rooted at the given node.
     *
     * @param curr the current node being examined
     * @return the number of nodes in the subtree rooted at curr
     */
    private int sizeHelper(BinaryNode<T> curr){
        // Base case: if the current node is null, 
        // there are no nodes in this branch
        if(curr == null){
            return 0;
        }else{
            // counts the Nodes for the left and right sub tree and add one for the current Node.
            return sizeHelper(curr.left) + sizeHelper(curr.right) + 1; 
        }
    }
    /**
     * Checks if the data structure is empty.
     *
     * @return true if the size of the structure is 0, false otherwise
     */
    @Override
    public boolean isEmpty(){
        return size() == 0;
    }
    /**
     * Removes all elements from the data structure.
     * After this call, the structure will be empty.
     */
    @Override
    public void clear(){    
        root = null;
    }

    public boolean test1() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(10);
        bst.insert(5);   // left
        bst.insert(15);  // right
        bst.insert(12);  // right-left
        bst.insert(20);  // right-right
        boolean result = bst.contains(10)   // root
            && bst.contains(5)    // left
            && bst.contains(15)   // right
            && bst.contains(12)   // interior
            && bst.contains(20)   // leaf
            && bst.size() == 5;
        bst.clear();
        return result && bst.size() == 0;
    }

    /** Test contains on a String tree with differently shaped structure */
    public boolean test2() {
        BinarySearchTree<String> bst = new BinarySearchTree<>();
        bst.insert("mango");
        bst.insert("apple");
        bst.insert("zebra");
        bst.insert("banana");
        bst.insert("pear");
        boolean result = bst.contains("mango")   // root
            && bst.contains("apple")   // left
            && bst.contains("zebra")   // right
            && bst.contains("banana")  // left-right
            && bst.contains("pear")    // right-left
            && !bst.contains("kiwi"); // absent value
            bst.clear();
        return result && bst.size() == 0; 
    }

    /** Test size and clear with multiple insertions */
    public boolean test3() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        for (int i = 1; i <= 7; i++) {
            bst.insert(i);
        }

        boolean correctSize = bst.size() == 7;
        bst.clear();
        boolean cleared = bst.isEmpty();

        return correctSize && cleared;
    }

    
    public static void main(String[] args) {
        BinarySearchTree<Integer> dummy = new BinarySearchTree<>();
        System.out.println("test1: " + (dummy.test1() ? "PASS" : "FAIL"));
        System.out.println("test2: " + (dummy.test2() ? "PASS" : "FAIL"));
        System.out.println("test3: " + (dummy.test3() ? "PASS" : "FAIL"));
    }
}
