/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: Binary Rotation class
// Course: CS 400 Fall 2025
//
// Author: Ayush Patra
// Email: apatra8@wisc.edu
// Lecturer: Florian Heimerl
//
///////////////////////////////////////////////,////////////////////////////
/**
 * BSTRotation provides rotation operations for a binary search tree.
 * It extends {@code BinarySearchTree_Placeholder} and implements 
 * both left and right rotations depending on the relationship 
 * between the given parent and child nodes.
 *
 *
 * @author Ayush Patra
 */
public class BSTRotation <T extends Comparable<T>> extends BinarySearchTree<T> {
    /**
     * Performs the rotation operation on the provided nodes within this tree.
     * When the provided child is a left child of the provided parent, this
     * method will perform a right rotation. When the provided child is a right
     * child of the provided parent, this method will perform a left rotation.
     * When the provided nodes are not related in one of these ways, this
     * method will either throw a NullPointerException: when either reference is
     * null, or otherwise will throw an IllegalArgumentException.
     *
     * @param child is the node being rotated from child to parent position 
     * @param parent is the node being rotated from parent to child position
     * @throws NullPointerException when either passed argument is null
     * @throws IllegalArgumentException when the provided child and parent
     *     nodes are not initially (pre-rotation) related that way
     */
    protected void rotate(BinaryNode<T> child, BinaryNode<T> parent)
                        throws NullPointerException, IllegalArgumentException {
        // TODO: Implement this method.
        if(child == null || parent == null){
            throw new NullPointerException();
        } else if (parent.getLeft() != child && parent.getRight() != child){
            throw new IllegalArgumentException();
        } else {
            // root case 
            if(root.equals(parent)){
                root = child;
                child.setParent(null);
            }else{
                BinaryNode<T> grandParent = parent.getParent();
                if(grandParent.getRight() == parent){
                    grandParent.setRight(child);
                }else if(grandParent.getLeft() == parent){
                    grandParent.setLeft(child);
                }
                child.setParent(grandParent);
            }
            // left and right rotate
            if(parent.getLeft() == child){
                BinaryNode<T> temp = child.getRight();
                parent.setLeft(temp);
                if(temp != null){
                    
                    temp.setParent(parent);
                }
                child.setRight(parent);
                parent.setParent(child);
            }else{
                BinaryNode<T> temp = child.getLeft();
                parent.setRight(temp);
                if(temp != null){
                    
                    temp.setParent(parent);
                }
                child.setLeft(parent);
                parent.setParent(child);
            }

        }
    }

    // Test 1: Simple right rotation at root
    public boolean test1() {
        //      10                5
        //     /        ->          \
        //    5                      10
        BinaryNode<T> parent = new BinaryNode<>((T)(Integer)10);
        BinaryNode<T> child = new BinaryNode<>((T)(Integer)5);
        parent.setLeft(child);
        child.setParent(parent);
        root = parent;

        rotate(child, parent);

        // After rotation, root should be 5, with right child 10
        return root == child &&
               child.getRight() == parent &&
               parent.getLeft() == null &&
               parent.getParent() == child;
    }

    // Test 2: Simple left rotation at root
    public boolean test2() {
        //    10                    20
        //      \        ->        /
        //       20              10
        BinaryNode<T> parent = new BinaryNode<>((T)(Integer)10);
        BinaryNode<T> child = new BinaryNode<>((T)(Integer)20);
        parent.setRight(child);
        child.setParent(parent);
        root = parent;

        rotate(child, parent);

        // After rotation, root should be 20, with left child 10
        return root == child &&
               child.getLeft() == parent &&
               parent.getRight() == null &&
               parent.getParent() == child;
    }

    // Test 3: Rotation with extra children (both sides populated)
    public boolean test3() {
        //        10                  5
        //       /  \     ->        /   \
        //      5   15             2     10
        //     / \                      /  \
        //    2   7                    7    15
        BinaryNode<T> parent = new BinaryNode<>((T)(Integer)10);
        BinaryNode<T> child = new BinaryNode<>((T)(Integer)5);
        BinaryNode<T> leftGrand = new BinaryNode<>((T)(Integer)2);
        BinaryNode<T> rightGrand = new BinaryNode<>((T)(Integer)7);
        BinaryNode<T> parentRight = new BinaryNode<>((T)(Integer)15);

        root = parent;
        parent.setLeft(child);
        parent.setRight(parentRight);
        child.setParent(parent);

        child.setLeft(leftGrand);
        leftGrand.setParent(child);

        child.setRight(rightGrand);
        rightGrand.setParent(child);

        parentRight.setParent(parent);

        rotate(child, parent);

        // Now root should be 5, with right = 10
        return root == child &&
               child.getRight() == parent &&
               child.getLeft() == leftGrand &&
               parent.getLeft() == rightGrand &&
               parent.getRight() == parentRight &&
               rightGrand.getParent() == parent &&
               parentRight.getParent() == parent;
    }

    // === MAIN METHOD TO RUN TESTS ===
    public static void main(String[] args) {
        BSTRotation<Integer> tree = new BSTRotation<>();
        System.out.println("Test1 (Right rotation at root): " + tree.test1());
        System.out.println("Test2 (Left rotation at root): " + tree.test2());
        System.out.println("Test3 (Rotation w/ children): " + tree.test3());
    }

    
}
