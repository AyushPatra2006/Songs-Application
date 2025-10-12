import java.lang.NullPointerException;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
@SuppressWarnings("unchecked")
public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T>{
	/**
	* No args Constructor
	*
	*/
	
	public RedBlackTree(){
		super();
	}
	/**
 	* Inserts the specified data into this RedBlackTree. 
 	* If the data is {@code null}, a {@link NullPointerException} is thrown. 
 	* After the new node is inserted using standard BST rules, the red-black
 	* tree properties are restored by calling {@code ensureRedProperty}.
	* Finally, the root of the tree is enforced to be black.
	*
	* @param data the value to insert into the tree
 	* @throws NullPointerException if {@code data} is {@code null}
 	*/
	@Override
	public void insert(T data) throws NullPointerException {
		if (data == null) throw new NullPointerException();
		RedBlackNode<T> newNode = new RedBlackNode<>(data);
		
		if (root == null){
			root = newNode;
			if(!((RedBlackNode<T>)root).isBlackNode()){
				((RedBlackNode<T>)root).flipColor();
			}
		}else{
			insertHelper((RedBlackNode<T>)root, newNode);
			ensureRedProperty(newNode);
			if(!((RedBlackNode<T>)root).isBlackNode()){
                                ((RedBlackNode<T>)root).flipColor();
                        }
		}
	}
	/**
     	* Recursive helper method for inserting a new node into the BST.
     	* 
     	* @param curr the current node being compared against
     	* @param newNode the new node to insert into the tree
     	*/
    	protected void insertHelper(RedBlackNode<T> curr, RedBlackNode<T> newNode){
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
     	* Checks if a new red node in the RedBlackTree causes a red property violation
     	* by having a red parent. If this is not the case, the method terminates without
     	* making any changes to the tree. If a red property violation is detected, then
     	* the method repairs this violation and any additional red property violations
     	* that are generated as a result of the applied repair operation.
     	* Using this method might cause nodes with a value equal to the value of one of
     	* their ancestors to appear within the left and the right subtree of that ancestor,
     	* even if the original insertion procedure consistently inserts such nodes into only
     	* the left or the right subtree. But it will preserve the ordering of nodes within
     	* the tree.
     	* @param newNode a newly inserted red node, or a node turned red by previous repair
     	*/
    	protected void ensureRedProperty(RedBlackNode<T> newNode) {
        	// TODO: Implement this method.
		if(newNode == root){
			if(!newNode.isBlackNode()){
                                newNode.flipColor();
                        }
		}

		RedBlackNode<T> parent = newNode.getParent();
    		RedBlackNode<T> grandparent = (parent != null) ? parent.getParent() : null;
		if(parent == null || parent.isBlackNode()){
			return;
		}
		
		RedBlackNode<T> uncle= null;
		if (grandparent != null) {
     			if (parent == grandparent.getLeft()) {
        			uncle = grandparent.getRight();
        		} else {
        			uncle = grandparent.getLeft();
        		}
    		}

		if(uncle != null && !uncle.isBlackNode()){
			uncle.flipColor();
			parent.flipColor();
			grandparent.flipColor();
			ensureRedProperty(grandparent);
		}else{
			if (parent == grandparent.getLeft() && newNode == parent.getRight()) {
                        	rotate(newNode, parent);  
                        	newNode = parent;         
                        	parent = newNode.getParent();
                	} else if (parent == grandparent.getRight() && newNode == parent.getLeft()) {
                        	rotate(newNode, parent);  
                        	newNode = parent;
                        	parent = newNode.getParent();
                	}
			rotate(parent,grandparent);
			parent.flipColor();
		        grandparent.flipColor();
		}
		
    	}
	/**
     	* Test Case 1: Insert the first node into the tree.
     	* Ensures that the root is always black.
     	* This corresponds to the trivial "insert root" case.
     	*/
	@Test
    	public void testInsertRootIsBlack() {
        	RedBlackTree<Integer> tree = new RedBlackTree<>();
        	tree.insert(10);

        	RedBlackNode<Integer> root = (RedBlackNode<Integer>) tree.root;
        	assertNotNull(root, "Root should not be null after insertion.");
        	assertTrue(root.isBlackNode(), "Root must always be black.");
    	}
	/**
     	* Test insertion of 'L' into the given red-black tree (Quiz example).
     	* This checks that ensureRedProperty correctly handles recoloring
     	* and rotation when inserting under a red parent with a red uncle.
     	*/
    	@Test
    	public void testRedAuntExample() {
        	RedBlackTree<String> tree = new RedBlackTree<>();

        	// Build the initial tree manually using inserts
        	tree.insert("M");
        	tree.insert("E");
        	tree.insert("T");
        	tree.insert("B");
        	tree.insert("K");
        	tree.insert("P");
        	tree.insert("W");
        	tree.insert("N");
        	tree.insert("Q");

        	// Now insert the letter L
        	tree.insert("L");

        	// Get the root
        	RedBlackNode<String> root = (RedBlackNode<String>) tree.root;

        	// === Assertions ===
        	assertEquals("M", root.getData(), "Root should still be M");
        	assertTrue(root.isBlackNode(), "Root must be black after repairs");

        	// Check E subtree
        	RedBlackNode<String> e = (RedBlackNode<String>) root.getLeft();
        	assertEquals("E", e.getData(), "Left child of M should be E");

        	// Check that K is still under E, and L is properly placed
        	RedBlackNode<String> k = (RedBlackNode<String>) e.getRight();
        	assertEquals("K", k.getData(), "Right child of E should be K");

        	RedBlackNode<String> l = (RedBlackNode<String>) k.getRight();
        	assertNotNull(l, "K should have right child L");
        	assertEquals("L", l.getData(), "Inserted node should be L");

        	// Check coloring rules
        	assertTrue(!e.isBlackNode(), "E should be Red");
        	assertTrue(k.isBlackNode() && !l.isBlackNode(),
                   "Repaired structure should ensure no red-red violation");

        	// (Optional) BFS/level-order traversal check if you have traversal method
        	// String bfs = tree.levelOrderTraversal();
        	// assertEquals("M E T B K P W N Q L", bfs);
    	}
	/**
 	* Test insertion of '6' into a red-black tree where the parent is red
 	* and the uncle is black. This checks that ensureRedProperty correctly
 	* performs rotations to fix the red-red violation.
 	*/
	@Test
	public void thirdTest() {
 	   	RedBlackTree<Integer> tree = new RedBlackTree<>();

    		// Build the initial tree manually using inserts
    		tree.insert(10);  // root
    		tree.insert(5);
    		tree.insert(20);
    		tree.insert(1);
    		tree.insert(7);
    		tree.insert(15);
    		tree.insert(25);

    		// Insert 6, which has red parent (7) and black uncle (1)
    		tree.insert(6);

    		// Get the root
    		RedBlackNode<Integer> root = (RedBlackNode<Integer>) tree.root;

    		// === Assertions ===
    		assertEquals(10, root.getData(), "Root should still be 10");
    		assertTrue(root.isBlackNode(), "Root must be black after repairs");

    		// Check left subtree
    		RedBlackNode<Integer> node5 = (RedBlackNode<Integer>) root.getLeft();
    		assertEquals(5, node5.getData(), "Left child of 10 should be 5");
    		assertTrue(!node5.isBlackNode(), "Node 5 should be Red");

    		// Check right child of 5 (parent of inserted node)
    		RedBlackNode<Integer> node7 = (RedBlackNode<Integer>) node5.getRight();
    		assertEquals(7, node7.getData(), "Right child of 5 should be 7");
    		assertTrue(node7.isBlackNode(), "Node 7 should be black");

    		// Check inserted node 6
    		RedBlackNode<Integer> node6 = (RedBlackNode<Integer>) node7.getLeft();
    		assertNotNull(node6, "Node 7 should have left child 6");
    		assertEquals(6, node6.getData(), "Inserted node should be 6");
    		assertTrue(!node6.isBlackNode(), "Node 6 should be red");

    		// Check uncle node 1 is still black
    		RedBlackNode<Integer> node1 = (RedBlackNode<Integer>) node5.getLeft();
    		assertEquals(1, node1.getData(), "Left child of 5 should be 1 (uncle)");
    		assertTrue(node1.isBlackNode(), "Uncle node 1 should be Black");
	}
}
