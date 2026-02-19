import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    @Override
    protected void rotate(BinaryNode<T> child, BinaryNode<T> parent) {
        if (child == null || parent == null) return;
        BinaryNode<T> grandparent = parent.getUp();

        // 1. Perform child-swap logic
        if (parent.getLeft() == child) {
            parent.setLeft(child.getRight());
            if (child.getRight() != null) child.getRight().setUp(parent);
            child.setRight(parent);
        } else {
            parent.setRight(child.getLeft());
            if (child.getLeft() != null) child.getLeft().setUp(parent);
            child.setLeft(parent);
        }

        // 2. Fix parent (up) pointers
        child.setUp(grandparent);
        parent.setUp(child);

        // 3. Connect grandparent to the new child
        if (grandparent == null) {
            this.root = child;
        } else if (grandparent.getLeft() == parent) {
            grandparent.setLeft(child);
        } else {
            grandparent.setRight(child);
        }
    }

    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        if (newNode == this.root || newNode.getUp() == null) return;

        RedBlackNode<T> parent = (RedBlackNode<T>) newNode.getUp();
        if (parent.isBlackNode()) return;

        RedBlackNode<T> grandparent = (RedBlackNode<T>) parent.getUp();
        if (grandparent == null) return;

        RedBlackNode<T> uncle = (grandparent.getLeft() == parent) 
            ? (RedBlackNode<T>) grandparent.getRight() 
            : (RedBlackNode<T>) grandparent.getLeft();

        // Case 1: Uncle is Red
        if (uncle != null && !uncle.isBlackNode()) {
            parent.isBlackNode = true;
            uncle.isBlackNode = true;
            grandparent.isBlackNode = false;
            ensureRedProperty(grandparent);
        } else {
            // Case 2 & 3: Uncle is Black or Null
            if (grandparent.getLeft() == parent) {
                if (parent.getRight() == newNode) {
                    rotate(newNode, parent);
                    RedBlackNode<T> temp = parent;
                    parent = newNode;
                    newNode = temp;
                }
                parent.isBlackNode = true;
                grandparent.isBlackNode = false;
                rotate(parent, grandparent);
            } else {
                if (parent.getLeft() == newNode) {
                    rotate(newNode, parent);
                    RedBlackNode<T> temp = parent;
                    parent = newNode;
                    newNode = temp;
                }
                parent.isBlackNode = true;
                grandparent.isBlackNode = false;
                rotate(parent, grandparent);
            }
        }
    }

    @Override
    public void insert(T data) {
        if (data == null) throw new NullPointerException();

        RedBlackNode<T> newNode = new RedBlackNode<>(data);
        newNode.isBlackNode = false;

        if (this.root == null) {
            this.root = newNode;
        } else {
            // Manual insert to ensure 'up' pointers are correctly set
            BinaryNode<T> curr = this.root;
            BinaryNode<T> prev = null;
            while (curr != null) {
                prev = curr;
                int cmp = data.compareTo(curr.getData());
                if (cmp == 0) throw new IllegalArgumentException("Duplicate data");
                curr = (cmp < 0) ? curr.getLeft() : curr.getRight();
            }
            
            newNode.setUp(prev);
            if (data.compareTo(prev.getData()) < 0) prev.setLeft(newNode);
            else prev.setRight(newNode);
        }

        ensureRedProperty(newNode);
        ((RedBlackNode<T>)this.root).isBlackNode = true;
    }

    // --- Provided JUnit Tests ---
    @Test
    public void testRecoloring() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(50); tree.insert(30); tree.insert(70); tree.insert(20);
        assertTrue(((RedBlackNode<Integer>)tree.root).isBlackNode());
    }

    @Test
    public void testSingleRotation() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(50); tree.insert(40); tree.insert(30);
        assertEquals(40, tree.root.getData());
    }

    @Test
    public void testDoubleRotation() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(50); tree.insert(30); tree.insert(40);
        assertEquals(40, tree.root.getData());
    }
}
