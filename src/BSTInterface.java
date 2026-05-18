//interface for BinarySearchTree
public interface BSTInterface<T extends Comparable<T>>{
    //vars to indicate traversal
    public static final int INORDER = 1;
    public static final int PREORDER = 2;
    public static final int POSTORDER = 3;
    //abstract methods
    void add(T elem);
    //adds to the tree making sure the left child is less that root and the right child is greater than root
    boolean isEmpty();
    //returns true if the tree has no nodes and false otherwise
    int size();
    //returns the size of the tree
    boolean contains(T elem);
    //returns true if the tree contains elem and false otherwise
    T get(T elem);
    //returns null if the elem is not in tree if not it returns elem
    int reset(int orderType);
    //resets the traversal to original based on order type
    T getNext(int orderType);
    //gets the next piece of data in the traversal based on order type
}
