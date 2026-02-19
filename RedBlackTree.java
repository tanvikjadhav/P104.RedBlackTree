/**
 * Red-Black Tree implementation for CS400 P104.
 * Step 4 midweek submission version.
 *
 * NOTE:
 * ensureRedProperty is intentionally left empty for Step 4.
 */
public class RedBlackTree<T extends Comparable<T>> extends BSTRotation {

    public RedBlackTree() {
        super();
    }

    /**
     * Checks and repairs red property violations.
     * (Left empty for midweek submission.)
     */
    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // TODO: implement in Step 5
    }

    /**
     * Inserts data into the Red-Black Tree.
     * Newly inserted nodes are red, and root is always black.
     */
    @Override
    public void insert(Comparable data) {
        if (data == null) {
            throw new NullPointerException();
        }

        RedBlackNode<T> newNode = new RedBlackNode<>((T) data);

        // empty tree → root black
        if (this.root == null) {
            this.root = newNode;
            ((RedBlackNode<T>) this.root).isBlackNode = true;
            return;
        }

        // normal BST insert
        insertHelper(newNode, this.root);

        // DO NOT call ensureRedProperty in Step 4

        // root always black
        ((RedBlackNode<T>) this.root).isBlackNode = true;
    }
}
