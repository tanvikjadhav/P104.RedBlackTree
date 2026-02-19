public class RedBlackTree<T extends Comparable<T>> extends BinarySearchTree<T> {

    public RedBlackTree() {
        super();
    }

    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // intentionally empty for midweek
    }

    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        RedBlackNode<T> newNode = new RedBlackNode<>(data);

        if (this.root == null) {
            this.root = newNode;
            ((RedBlackNode<T>) this.root).isBlackNode = true;
            return;
        }

        insertHelper(newNode, this.root);
        ensureRedProperty(newNode);

        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
