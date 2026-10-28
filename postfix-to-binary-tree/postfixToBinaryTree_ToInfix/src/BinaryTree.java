public class BinaryTree<T> {
    private T value;
    private BinaryTree<T> left;
    private BinaryTree<T> right;

    public BinaryTree(T value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }

    public BinaryTree(T value, BinaryTree<T> left, BinaryTree<T> right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public BinaryTree<T> getLeft() {
        return left;
    }

    public void setLeft(BinaryTree<T> left) {
        this.left = left;
    }

    public BinaryTree<T> getRight() {
        return right;
    }

    public void setRight(BinaryTree<T> right) {
        this.right = right;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    public boolean isEmpty() {
        return value == null;
    }
    public void insert(T value) {
        if (this.value == null) {
            return;
        } else if (left == null) {
            left = new BinaryTree<>(value);
        } else if (right == null) {
            right = new BinaryTree<>(value);
        } else {
            throw new IllegalStateException("Cannot insert");
        }
    }
    public int getHeight() {
        if (isEmpty()) {
            return -1;
        }
        if (isLeaf()) {
            return 0;
        }
        int leftHeight = (left != null) ? left.getHeight() : 0;
        int rightHeight = (right != null) ? right.getHeight() : 0;
        return 1 + Math.max(leftHeight, rightHeight);
    }
}