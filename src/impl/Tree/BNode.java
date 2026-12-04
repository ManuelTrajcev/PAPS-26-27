package impl.Tree;

public class BNode<E> {
    public E value;
    public BNode<E> left;
    public BNode<E> right;
    public BNode<E> parent;

    public static int LEFT = 1;
    public static int RIGHT = 2;

    public BNode(E value, BNode<E> parent) {
        this.parent = parent;
        this.value = value;
        left = null;
        right = null;
    }
    public BNode(E value) {
        this.parent = null;
        this.value = value;
        left = null;
        right = null;
    }

    public BNode(E value, BNode<E> left, BNode<E> right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }

}
