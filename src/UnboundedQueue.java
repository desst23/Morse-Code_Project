public class UnboundedQueue<T extends Comparable<T>>{
    //variables
    private LLNode<T> front;
    private LLNode<T> rear;
    //constructor
    public UnboundedQueue(){
        front = null;
        rear = null;
    }
    //returns the info on the data in the nodethat is dequeue
    public T dequeue(){
        if(front == null){
            return null;
        }
        T removed = front.getInfo();
        front = front.getLink();
        return removed;
    }
    //adds a node to queue at the end
    public void enqueue(T elem){
        LLNode<T> temp = new LLNode<T>(elem);
        //if the queue is empty
        if(rear == null){
            //since queue is empty front is empty so make front equal to node
            front = temp;
        }
        else {
            rear.setLink(temp);
        }
        rear = temp;
    }
    //returns if the queue is empty or not
    public boolean isEmpty(){
        return(front==null);
    }

}
