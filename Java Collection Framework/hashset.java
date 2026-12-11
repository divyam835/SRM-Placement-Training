import java.util.Arrays;
import java.util.*;
class hashset {
    public static void main(String[] args) {
       HashSet<Integer> s = new HashSet<>();
       s.add(10);
       s.add(140);
       s.add(130);
       s.add(170);
       s.add(160);

       System.out.println(s);

       s.add(69);
       s.add(69);
       s.add(69);
       
       System.out.println(s);
       
    }
}
