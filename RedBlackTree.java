import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // Base case: if newNode is root or parent is black, no violation
        if (newNode == this.root || ((RedBlackNode<T>)newNode.getUp()).isBlackNode) {
            return;
        }

        RedBlackNode<T> parent = (RedBlackNode<T>) newNode.getUp();
        RedBlackNode<T> grandparent = (RedBlackNode<T>) parent.getUp();
        
        // If parent is red, grandparent MUST exist because root is always black
        RedBlackNode<T> uncle = (parent == grandparent.getLeft()) 
                                ? (RedBlackNode<T>)grandparent.getRight() 
                                : (RedBlackNode<T>)grandparent.getLeft();

        // CASE 1: Uncle is Red -> Recoloring
        if (uncle != null && !uncle.isBlackNode) {
            parent.isBlackNode = true;
            uncle.isBlackNode = true;
            grandparent.isBlackNode = false;
            // Recursive call to check if grandparent now violates property
            ensureRedProperty(grandparent);
        } 
        // CASE 2 & 3: Uncle is Black or Null -> Rotations
        else {
            // Case 2: Line orientation (LL or RR)
            if (parent == grandparent.getLeft() && newNode == parent.getLeft()) {
                parent.isBlackNode = true;
                grandparent.isBlackNode = false;
                rotate(parent, grandparent);
            } else if (parent == grandparent.getRight() && newNode == parent.getRight()) {
                parent.isBlackNode = true;
                grandparent.isBlackNode = false;
                rotate(parent, grandparent);
            }
            // Case 3: Zig-zag orientation (LR or RL)
            else if (parent == grandparent.getLeft() && newNode == parent.getRight()) {
                rotate(newNode, parent);
                ensureRedProperty(parent); // Now parent is the bottom node, recurse
            } else if (parent == grandparent.getRight() && newNode == parent.getLeft()) {
                rotate(newNode, parent);
                ensureRedProperty(parent);
            }
        }
    }

    @Override
    public void insert(T data) throws NullPointerException, IllegalArgumentException {
        if (data == null) throw new NullPointerException("Cannot insert null");
        
        RedBlackNode<T> newNode = new RedBlackNode<>(data);
        
        // If the tree is empty, initialize root as black
        if (this.root == null) {
            this.root = newNode;
            ((RedBlackNode<T>)this.root).isBlackNode = true;
        } else {
            // Insert standard BST node
            insertHelper(newNode, this.root);
            newNode.isBlackNode = false; // New nodes are always red initially
            ensureRedProperty(newNode);
            ((RedBlackNode<T>)this.root).isBlackNode = true; // Safety enforce
        }
    }

    // --- JUNIT TESTS ---
    
    @Test
    public void testRecoloring() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(50); // Root (Black)
        tree.insert(30); // Left (Red)
        tree.insert(70); // Right (Red)
        tree.insert(20); // Causes uncle (70) to be red -> triggers recolor
        
        assertTrue(((RedBlackNode<Integer>)tree.root).isBlackNode);
        assertTrue(((RedBlackNode<Integer>)((RedBlackNode<Integer>)tree.root).getLeft()).isBlackNode);
        assertTrue(((RedBlackNode<Integer>)((RedBlackNode<Integer>)tree.root).getRight()).isBlackNode);
    }

    @Test
    public void testSingleRotation() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(50); 
        tree.insert(40); 
        tree.insert(30); // Triggers single right rotation
        
        // The new root should be black, and its children red
        assertTrue(((RedBlackNode<Integer>)tree.root).isBlackNode);
        assertFalse(((RedBlackNode<Integer>)((RedBlackNode<Integer>)tree.root).getLeft()).isBlackNode);
        assertFalse(((RedBlackNode<Integer>)((RedBlackNode<Integer>)tree.root).getRight()).isBlackNode);
    }

    @Test
    public void testDoubleRotation() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(50);
        tree.insert(30);
        tree.insert(40); // Triggers Zig-Zag double rotation
        
        assertTrue(((RedBlackNode<Integer>)tree.root).isBlackNode);
        assertFalse(((RedBlackNode<Integer>)((RedBlackNode<Integer>)tree.root).getLeft()).isBlackNode);
        assertFalse(((RedBlackNode<Integer>)((RedBlackNode<Integer>)tree.root).getRight()).isBlackNode);
    }
}
