//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PitaQueue pq = new PitaQueue();
        pq.enqueue("betül",2);
        pq.enqueue("burcin" , 3);
        pq.enqueue("zeynep",4);
        pq.enqueue("tugba",5);
        pq.print();
        System.out.println("size: " + pq.size);
        System.out.println("Deleted order: " + pq.dequeue());
        System.out.println("size: " + pq.size);

    }
}