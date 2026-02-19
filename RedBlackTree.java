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

    @Override
    public void insert(T data) {
        if (data == null)
            throw new NullPointerException();

        // create RED node
        RedBlackNode<T> newNode = new RedBlackNode<>(data);

        // CASE 1: empty tree
        if (this.root == null) {
            this.root = newNode;
            newNode.isBlackNode = true; // root must be black
            return;
        }

        // CASE 2: manual BST insert (NO BinaryNode creation)
        BinaryNode<T> current = this.root;
        while (true) {
            int cmp = data.compareTo(current.data);

            if (cmp == 0) {
                return; // duplicates ignored
            } else if (cmp < 0) {
                if (current.leftChild == null) {
                    current.leftChild = newNode;
                    newNode.parent = current;
                    break;
                }
                current = current.leftChild;
            } else {
                if (current.rightChild == null) {
                    current.rightChild = newNode;
                    newNode.parent = current;
                    break;
                }
                current = current.rightChild;
            }
        }

        // midweek: do nothing for fixing
        ensureRedProperty(newNode);

        // root always black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
