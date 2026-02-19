public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    public RedBlackTree() {
        super();
    }

    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // empty for midweek
    }

    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        super.insert(data);

        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
