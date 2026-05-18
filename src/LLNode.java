public class LLNode<T extends Comparable<T>> {
    //variables
    T info;
    LLNode<T> link;
   //constructor
    public LLNode(T info) {
        this.info = info;
        this.link = null;
    }
    //setter and getter methods
    public T getInfo() {
        return info;
    }

    public void setInfo(T info) {
        this.info = info;
    }

    public LLNode<T> getLink() {
        return link;
    }

    public void setLink(LLNode<T> link) {
        this.link = link;
    }
}
