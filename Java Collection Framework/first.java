import java.util.ArrayList;
import java.util.Iterator;

public class first {
    public static void main(String [] lunds){
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list2.add(100);
        list2.add(200);
        list2.add(300);
        list2.add(400);

        System.out.println(list);
        System.out.println(list2);
        
        list.addAll(list2);
        System.out.println(list);
        
        int a = list.size();
        System.out.println(a);

        Iterator<Integer> iterator = list.iterator();

        System.out.println("Multipkly by 10 :- ");
        while(iterator.hasNext()){
            System.out.print(iterator.next()*10 + " ");
        }
    }
    
}
