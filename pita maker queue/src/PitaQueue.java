public class PitaQueue {
    Node front;
    Node rear;
    int size;

    public PitaQueue(){
        front = null;
        rear = null;
        size = 0;
    }
    public void enqueue(String name,int number){
        Node newOrder = new Node(name,number);
        if(isEmpty()){
            front = rear = newOrder;
        }
        else{
            rear.next = newOrder;
            rear = newOrder;
        }
        size++;
    }
    public String dequeue(){
        Node deleted = front;
        if(isEmpty()){
            System.out.println("The queue is empty. There no element to delete");
        }
        else{
            front = front.next;
        }
        size--;
        return front.toString();
    }
    public void print(){
        if(isEmpty()){
            System.out.println("The queue is empty. There no element to delete");
            return;
        }
        Node temp = front;
        while (temp != null){
            System.out.println(temp);
            temp = temp.next;
        }

    }
    public boolean isEmpty(){
        return size == 0;
    }


}
