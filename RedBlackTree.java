public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    public RedBlackTree() {
        super();
    }

    /**
     * Checks and repairs red property violations.
     * (Left empty for midweek submission.)
     */
    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // TODO: implement later
    }

    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        RedBlackNode<T> newNode = new RedBlackNode<>(data);

        // case: empty tree → new root must be black
        if (this.root == null) {
            this.root = newNode;
            ((RedBlackNode<T>) this.root).isBlackNode = true;
            return;
        }

        // normal BST insert
        insertHelper(newNode, this.root);

        // fix possible red-red violation
        ensureRedProperty(newNode);

        // root must always be black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
