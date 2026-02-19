public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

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
     * OVERRIDE node creation so BST never creates BinaryNode.
     */
    @Override
    protected BinaryNode<T> createNode(T data) {
        return new RedBlackNode<>(data);
    }

    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        // create RED node
        RedBlackNode<T> newNode = new RedBlackNode<>(data);

        // empty tree → root must be black
        if (this.root == null) {
            this.root = newNode;
            newNode.isBlackNode = true;
            return;
        }

        // normal BST insert
        insertHelper(newNode, this.root);

        // fix red-red violation
        ensureRedProperty(newNode);

        // root always black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
