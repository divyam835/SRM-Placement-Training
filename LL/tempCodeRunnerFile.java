import java.util.LinkedList;

class Basic {
    static class node{
        int data;
        node next;

        node(int data){
            this.data = data;
            this.next = null;
        }

        node head = null;

        void insertEnd(int data){
            node newNode = new node(data);

            if(head == null){
                head = newNode;
                return;
            }
            else{
                node temp = head;
                while(temp.next != null){
                    temp = temp.next;
                }
                temp.next = newNode;
            }
        }
        void insertStart(int data){
            node newNode = new node(data);
            if(head == null){
                head = newNode;
                return;
            }
            else{
                newNode.next = head;
                head = newNode;
            }
        }
        void insertAtP(int data, int p){
            node newNode = new node(data);
            node temp = head;

            if(head == null){
                head = newNode;
                return;
            }
            else{
                for(int i = 0; i<p-1; i++){
                    temp = temp.next;
                }
                temp.next = newNode;
                temp = temp.next;
                newNode.next = temp;
            }
        }
        void displayLl(){
            node temp = head;
            int count = 0;
            while(temp != null){
                System.out.println("Node " + count + " Data :- " + temp.data);
                System.out.println("Node " + count + " Next :- " + temp.next);
                System.out.println();
                temp = temp.next;
            }
        }
        boolean search(int target){
            node temp = head;

            while(temp != null){
                if(temp.data == target){
                    return true;
                }
                temp = temp.next;
            }
            return false;
        }
    }

    public static void main(String[] args) {
       LinkedList chain = new LinkedList();

       chain.insertStart(10);
       chain.insertStart(20);
       chain.insertStart(30);
       chain.insertStart(40);
       chain.insertStart(50);

       System.out.println("Original list:");
       chain.display();
    }
}