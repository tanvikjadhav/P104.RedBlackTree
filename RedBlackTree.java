public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    public RedBlackTree() {
        super();
    }

    /**
     * Midweek: empty repair method
     */
    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // empty for midweek
    }

    /**
     * Inserts data as a red node and ensures root is black.
     */
    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        super.insert(data);

        ensureRedProperty((RedBlackNode<T>) this.root);

        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
