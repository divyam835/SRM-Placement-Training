import java.util.LinkedList;
import java.util.Queue;

public class second {
    public static void main(String[] lunds){
        Queue<Integer> q = new LinkedList<>();

        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        System.out.println("The queue : " + q);
        
        System.out.println("Peek " + q.peek());

        System.out.println("using poll : " + q.poll());
        System.out.println("The queue : " + q);
        
        }
}