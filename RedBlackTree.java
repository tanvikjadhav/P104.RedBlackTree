public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    public RedBlackTree() {
        super();
    }

    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // midweek empty
    }

    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        super.insert(data);

        ensureRedProperty((RedBlackNode<T>) this.root);

        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
