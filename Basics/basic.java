import java.util.Arrays;
import java.util.*;
class basic {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>(); 
        ArrayList<Integer> b = new ArrayList<Integer>(); 
        a.add(10);        
        a.add(120);        
        a.add(127);        
        a.add(150); 
        
        b.add(178);        
        b.add(1820);        
        b.add(17);        
        b.add(10); 
        
        a.addAll(b);
        System.out.println(a);
        
        
        
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(10);
        ll.add(20);
        ll.add(66);
        ll.add(67);
        System.out.println(ll);
        
        ll.add(4,6767);
        System.out.println(ll.get(4));

        ll.set(0, 100);
        System.out.println(ll);
        
        System.out.println(ll.getFirst());
        System.out.println(ll.getLast());
        
        ll.addFirst(13);
        ll.addLast(133);

        ll.replaceAll();
        System.out.println(ll);




        List<Integer> v = new Vector<>();
        v.add(101);
        v.add(1022);
        v.add(105);
        v.add(103);
        v.add(120);

        
    }
}
