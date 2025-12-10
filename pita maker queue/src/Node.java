public class Node {
    int number;
    String name;
    int paid;
    Node next;

    public Node(String name,int number){
        this.name = name;
        this.number = number;
        paid = number * 4;
        next = null;
    }
    public String toString(){
        return "Name: " + name + " Number of the pides required: " + number + " Amount to be paid: " + paid;
    }

}
