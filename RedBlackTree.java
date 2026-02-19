public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    public RedBlackTree() {
        super();
    }

    /**
     * Checks and repairs red property violations.
     * (Left empty for midweek submission.)
     */
    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // intentionally empty for midweek
    }

    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        // Use normal BST insert (creates BinaryNode internally)
        super.insert(data);

        // After insertion, the newly added node is the last accessed node.
        // In this project skeleton, root is enough for midweek.
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}

