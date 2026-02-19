import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // Base case: if newNode is root, or parent is black, there is no violation
        if (newNode == this.root) return;
        
        RedBlackNode<T> parent = newNode.getUp();
        if (parent == null || parent.isBlackNode) return;
        
        RedBlackNode<T> grandparent = parent.getUp();
        if (grandparent == null) return; 
        
        RedBlackNode<T> uncle = (parent == grandparent.getLeft()) ? grandparent.getRight() : grandparent.getLeft();

        // CASE 1: Uncle is Red -> Recoloring
        if (uncle != null && !uncle.isBlackNode) {
            parent.isBlackNode = true;
            uncle.isBlackNode = true;
            grandparent.isBlackNode = false;
            // Recursively check the grandparent
            ensureRedProperty(grandparent);
            return;
        } 
        
        // CASE 3: Zig-zag orientation (LR or RL) -> Needs initial rotation to become Case 2
        if (parent == grandparent.getLeft() && newNode == parent.getRight()) {
            rotate(newNode, parent);
            // Swap references so newNode acts as parent for the line case below
            RedBlackNode<T> temp = parent;
            parent = newNode;
            newNode = temp;
        } else if (parent == grandparent.getRight() && newNode == parent.getLeft()) {
            rotate(newNode, parent);
            // Swap references so newNode acts as parent for the line case below
            RedBlackNode<T> temp = parent;
            parent = newNode;
            newNode = temp;
        }
        
        // CASE 2: Line orientation (LL or RR) -> Needs recolor and single rotation
        parent.isBlackNode = true;
        grandparent.isBlackNode = false;
        
        if (parent == grandparent.getLeft()) {
            rotate(parent, grandparent); // LL Case
        } else {
            rotate(parent, grandparent); // RR Case
        }
    }

    @Override
    public void insert(T data) throws NullPointerException, IllegalArgumentException {
        if (data == null) throw new NullPointerException("Cannot insert null");
        
        RedBlackNode<T> newNode = new RedBlackNode<>(data);
        newNode.isBlackNode = false; // "ensures that any node inserted into the tree is a red node"
        
        if (this.root == null) {
            this.root = newNode;
        } else {
            // "uses BinarySearchTree’s insertHelper method"
            insertHelper(newNode, this.root);
            // "ensures that ensureRedProperty is called for every newly inserted red node"
            ensureRedProperty(newNode);
        }
        
        // "sets the color of the root node to black after the insertion"
        ((RedBlackNode<T>)this.root).isBlackNode = true;
    }

    // --- JUNIT TESTS ---
    
    /**
     * Tests Case 1 of the Red-Black Tree insertion (Recoloring).
     * This implements an example from the Q03.RBTInsert quiz where an uncle
     * is red, triggering a color flip rather than a rotation.
     */
    @Test
    public void testRecoloring() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        // Insert root node (turns black)
        tree.insert(50); 
        // Insert left and right children (both red)
        tree.insert(30); 
        // 
        tree.insert(70); 
        // Insert 20, causing uncle (70) to trigger recoloring
        tree.insert(20); 
        
        // Assert that the parent and uncle have been recolored black
        RedBlackNode<Integer> rootNode = (RedBlackNode<Integer>) tree.root;
        assertTrue(rootNode.isBlackNode);
        assertTrue(((RedBlackNode<Integer>)rootNode.getLeft()).isBlackNode);
        assertTrue(((RedBlackNode<Integer>)rootNode.getRight()).isBlackNode);
    }

    /**
     * Tests Case 2 of the Red-Black Tree insertion (Single Rotation).
     * This checks a line orientation (LL) requiring a right rotation 
     * and recoloring to balance the tree.
     */
    @Test
    public void testSingleRotation() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        // Insert root node
        tree.insert(50); 
        // Insert left child
        tree.insert(40); 
        // 
        // Insert left-left child, triggering right rotation
        tree.insert(30); 
        
        // Assert that the new root is 40 and it is black
        assertEquals(40, tree.root.data);
        assertTrue(((RedBlackNode<Integer>)tree.root).isBlackNode);
    }

    /**
     * Tests Case 3 of the Red-Black Tree insertion (Double Rotation).
     * This implements a Zig-Zag orientation (LR) requiring an initial
     * left rotation followed by a right rotation.
     */
    @Test
    public void testDoubleRotation() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        // Insert root node
        tree.insert(50);
        // Insert left child
        tree.insert(30);
        // 
        // Insert right child of left child, triggering double rotation
        tree.insert(40); 
        
        // Assert that the tree correctly balanced 40 to the root
        assertEquals(40, tree.root.data);
        RedBlackNode<Integer> rootNode = (RedBlackNode<Integer>) tree.root;
        assertFalse(((RedBlackNode<Integer>)rootNode.getLeft()).isBlackNode);
        assertFalse(((RedBlackNode<Integer>)rootNode.getRight()).isBlackNode);
    }
}
