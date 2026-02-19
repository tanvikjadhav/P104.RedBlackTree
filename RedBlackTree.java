public class RedBlackTree<T extends Comparable<T>> extends BinarySearchTree<T> {

    public RedBlackTree() {
        super();
    }

    /**
     * Checks and repairs red property violations.
     * Left empty for midweek submission.
     */
    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // intentionally empty for midweek
    }

    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        RedBlackNode<T> newNode = new RedBlackNode<>(data);

        // empty tree → root must be black
        if (this.root == null) {
            this.root = newNode;
            ((RedBlackNode<T>) this.root).isBlackNode = true;
            return;
        }

        // normal BST insert
        insertHelper(newNode, this.root);

        // repair red property (empty midweek)
        ensureRedProperty(newNode);

        // root must always be black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
