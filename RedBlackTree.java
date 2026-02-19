/**
 * RedBlackTree class for CS400 midweek submission.
 * Only minimal functionality required.
 */
public class RedBlackTree<T extends Comparable<T>> extends BinarySearchTree<T> {

    /**
     * Default constructor.
     */
    public RedBlackTree() {
        super();
    }

    /**
     * Checks and repairs red property violations.
     * (Intentionally empty for midweek submission.)
     */
    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // intentionally left blank
    }

    /**
     * Inserts a value into the Red-Black Tree.
     */
    @Override
    public void insert(T data) {
        if (data == null) {
            throw new NullPointerException();
        }

        RedBlackNode<T> newNode = new RedBlackNode<>(data);

        // case: empty tree → root must be black
        if (this.root == null) {
            this.root = newNode;
            ((RedBlackNode<T>) this.root).isBlackNode = true;
            return;
        }

        // normal BST insert
        insertHelper(newNode, this.root);

        // fix possible red-red violation (does nothing for midweek)
        ensureRedProperty(newNode);

        // root must always be black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
