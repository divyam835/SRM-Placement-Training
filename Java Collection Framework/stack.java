import java.util.Arrays;
import java.util.*;
class stack {
    public static void main(String[] args) {
       Stack<Integer> s = new Stack<>();

       s.push(10);
       s.push(140);
       s.push(130);
       s.push(170);
       s.push(160);

       s.pop();
       System.out.println(s);
       
       s.pop();
       System.out.println(s);
       
       System.out.println(s.peek());
    }
}
