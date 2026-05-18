public class BSTNode<T extends Comparable<T>>{
    //instance variables
    private T info;
    private BSTNode<T> right;
    private BSTNode<T> left;
    //constructor
    public BSTNode(T info){
        this.info = info;
        this.right = null;
        this.left = null;
    }
    //getter and setter methods
    public T getInfo() {
        return info;
    }
    public void setInfo(T info) {
        this.info = info;
    }

    public BSTNode<T> getLeft() {
        return left;
    }

    public void setLeft(BSTNode<T> left) {
        this.left = left;
    }

    public BSTNode<T> getRight() {
        return right;
    }

    public void setRight(BSTNode<T> right) {
        this.right = right;
    }
}
