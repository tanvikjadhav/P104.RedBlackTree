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

        super.insert(data);

        // root must always be black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
