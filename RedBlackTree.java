/**
 * Minimal RedBlackTree for CS400 P104 midweek submission.
 */
public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

    /**
     * Default constructor.
     */
    public RedBlackTree() {
        super();
    }

    /**
     * Checks and repairs red property violations.
     * Left empty for midweek submission.
     */
    protected void ensureRedProperty(RedBlackNode<T> newNode) {
        // intentionally empty
    }
}
