/**
 * RedBlackTree class for CS400 midweek submission.
 * Minimal functionality required.
 */
public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    /**
     * Default constructor.
     */
    public RedBlackTree() {
        super();
    }

    /**
     * Checks and repairs red property violations.
     * (Left empty for midweek submission.)
     */
    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // intentionally empty
    }

    /**
     * Inserts a value into the Red-Black Tree.
     */
    public void insert(T data) {
        if (data == null) {
            throw new NullPointerException();
        }

        RedBlackNode<T> newNode = new RedBlackNode<>(data);

        // empty tree → root must be black
        if (this.root == null) {
            this.root = newNode;
            ((RedBlackNode<T>) this.root).isBlackNode = true;
            return;
        }

        // normal BST insert (method provided by superclass)
        insertHelper(newNode, this.root);

        // fix red-red violation (does nothing in midweek)
        ensureRedProperty(newNode);

        // root must always be black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
