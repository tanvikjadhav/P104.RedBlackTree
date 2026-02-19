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

        // ALWAYS create RedBlackNode (never BinaryNode)
        RedBlackNode<T> newNode = new RedBlackNode<>(data);

        // Use BST insert from parent class
        super.insert(newNode);

        // Fix red-red violations later
        ensureRedProperty(newNode);

        // Root must always be black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}

