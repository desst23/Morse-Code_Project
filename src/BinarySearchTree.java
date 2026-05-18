public class BinarySearchTree<T extends Comparable<T>> implements BSTInterface<T> {
    //variables
    private BSTNode<T> root;
    private UnboundedQueue<T> inOrderQueue;
    private UnboundedQueue<T> preOrderQueue;
    private UnboundedQueue<T> postOrderQueue;
    private boolean found;
    //constructor
    public BinarySearchTree(){
        root = null;
        inOrderQueue = new UnboundedQueue<T>();
        preOrderQueue = new UnboundedQueue<T>();
        postOrderQueue = new UnboundedQueue<T>();
    }
    //add the elem to the BST following BST rules
    public void add(T elem){
        //set root to the root after the add is made using helper method
        root = recAdd(elem,root);
    }
    //Recursively adds the elem to the tree
    private BSTNode<T> recAdd(T elem, BSTNode<T> node){
        if(node == null){
            //base step: when the node is null node is set to a new node with elem
            node = new BSTNode<T>(elem);
        }
        else if(elem.compareTo(node.getInfo())<=0){
            //if elem is less than data in node then continue left
            node.setLeft(recAdd(elem,node.getLeft()));
        }
        else{
            //if elem is more than data in node then continue left
            node.setRight(recAdd(elem,node.getRight()));
        }
        return node;
    }
    //returns if the tree is empty
    public boolean isEmpty(){
        //if the root is null then there is no tree
        return(root==null);
    }
    //returns size of the tree
    public int size(){
        if(isEmpty()){
            return 0;
        }
        //uses recursize helper method
        return recSize(root);
    }
    //returns the size of the tree
    private int recSize(BSTNode<T> node){
        if(node.getLeft()==null && node.getRight() == null){
            //base step the node has no children so return 1
            return 1;
        }
        else if(node.getLeft() != null && node.getRight() != null){
            //node has two children add them and their children
            return recSize(node.getLeft())+ recSize(node.getRight()) + 1;
        }
        else if(node.getLeft() == null){
            //node has no left child add the right child and its children
            return recSize(node.getRight()) +1;
        }
        else{
            //node has no right child add the left child and its children
            return recSize(node.getLeft()) +1;
        }
    }
    //returns false if the elem isn't in the tree and true otherwise
    public boolean contains(T elem){
        //uses a helper method to traverse the tree
        return recContains(elem,root);
    }
    private boolean recContains(T elem, BSTNode<T> node){
        if(node==null){
            //reached the end of the traversal and haven't found it so it's not in the tree
            return false;
        }
        else if(elem.compareTo(node.getInfo())<0){
            return recContains(elem, node.getLeft());
        }
        else if(elem.compareTo(node.getInfo())>0){
            return recContains(elem, node.getRight());
        }
        else{
            return true;
        }
    }
    //tries to remove the elem, returns true if the elem is in the tree and removes it, false othwerwise
    public boolean remove(T elem){
        //uses helper method to recursively remove elem
        recRemove(elem,root);
        return found;//returns found which is updated by helper method
    }
    private BSTNode<T> recRemove(T elem, BSTNode<T> node){
        if(node == null){
            //at end of traversal and hasn't been found so it's not in the tree
            found = false;//update found
        }
        else if(elem.compareTo(node.getInfo())<0){
            //changes left of the node to reflect changes if they are made
            node.setLeft(recRemove(elem,node.getLeft()));
        }
        else if(elem.compareTo(node.getInfo())>0){
            //changes right of the node to reflect changes if they are made
            node.setRight(recRemove(elem,node.getRight()));
        }
        else{
            //if it's found use the helper method to find new node
            node = removeNode(node);
            found = true;
        }
        return node;
    }
    //returns the new node to replace the node removed
    private BSTNode<T> removeNode(BSTNode<T> node) {
        T data;
        if (node.getLeft() == null) {
            //no left child so right is returned
            return node.getRight();
        } else if (node.getRight() == null) {
            //no right child so right is returned
            return node.getLeft();
        } else{
            //two children so uses helper method to find the value right before it
            data = getPredecessor(node.getLeft());
            node.setInfo(data);//sets the node to value before it
            node.setLeft(recRemove(data, node.getLeft()));//recursively removes the predecessor's node
            return node;
        }
    }
    //returns the biggest value to the left before the node
    private T getPredecessor(BSTNode<T> node){
        while(node.getRight()!= null){
            node = node.getRight();
        }
        return node.getInfo();
    }
    //returns the element in the tree if it is in the tree
    public T get(T elem){
        //uses the helper method to get the elem
        return recGet(elem,root);
    }
    //recursive gets the data in the node that matches the elem
    private T recGet(T elem, BSTNode<T> node){
        if(node == null){
            //if it's in end of traversal then the elem is not in tree
            return null;
        }
        else if(elem.compareTo(node.getInfo())<0){
            return recGet(elem,node.getLeft());
        }
        else if(elem.compareTo(node.getInfo())>0){
            return recGet(elem,node.getRight());
        }
        else{
            //if it's found then return the info in the node
            return node.getInfo();
        }
    }
    //sets the inOrderQueue to the tree using in order traversal using recursion
    private void inOrder(BSTNode<T> node){
        if(node!= null) {
            inOrder(node.getLeft());
            inOrderQueue.enqueue(node.getInfo());
            inOrder(node.getRight());
        }
    }
    //sets the preOrderQueue to the tree using preorder traversal using recursion
    private void preOrder(BSTNode<T> node){
        if(node!= null) {
            preOrderQueue.enqueue(node.getInfo());
            preOrder(node.getLeft());
            preOrder(node.getRight());
        }
    }
    //sets the postOrderQueue to the tree using postorder traversal using recursion
    private void postOrder(BSTNode<T> node){
        if(node!=null) {
            postOrder(node.getLeft());
            postOrder(node.getRight());
            postOrderQueue.enqueue(node.getInfo());
        }
    }
    //resets the corresponding order queue based on order type
    public int reset(int orderType){
        if(orderType == INORDER){//INORDER = 1 from interface
            inOrderQueue = new UnboundedQueue<T>();
            inOrder(root);
        }
        if(orderType == PREORDER){//PREORDER = 2 from interface
            preOrderQueue = new UnboundedQueue<T>();
            preOrder(root);
        }
        if(orderType == POSTORDER){//POSTORDER = 3 from interface
            postOrderQueue = new UnboundedQueue<T>();
            postOrder(root);
        }
        return size();
    }
    //must be reset before getting next
    public T getNext(int orderType){
        T next = null;
        if(orderType == INORDER){//INORDER = 1 from interface
            next = inOrderQueue.dequeue();
        }
        if(orderType == PREORDER){//PREORDER = 2 from interface
            next = preOrderQueue.dequeue();
        }
        if(orderType == POSTORDER){//POSTORDER = 3 from interface
            next = postOrderQueue.dequeue();
        }
        return next;
    }
    //display the tree based on the order type
    public String display(int orderType){
        reset(orderType);//reset first
        String s = "";//create string var
        T next = getNext(orderType);//initialize next
        while(next!=null){//continue until end of traversal queue
            s += next + "\n";
            next = getNext(orderType);
        }
        return s;//return string
    }
}
