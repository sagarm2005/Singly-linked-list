public class SLL {
    
    class Node{
        int data;
        Node next;      

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    
    Node head;
       
    public void addFirst(int data){
        Node newNode=new Node(data);
        if(head==null){
           head=newNode;
        }else{
            newNode.next=head;
            head=newNode;
        }
    }

    public void addLast(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
        }
        
        else{
            Node currNode=head;
            while(currNode.next!=null){
                currNode=currNode.next;

            }
            currNode.next=newNode;
              
        }
    }

    public void print(){
        Node currNode=head;

        if(head==null) System.out.println("List is empty");

        while(currNode!=null){
            System.out.print(currNode.data +" ->");
            currNode=currNode.next;
        }
        System.out.println("Null");
    }

    public void removeDuplicate(){
        Node currNode=head;
       
        while(currNode!=null && currNode.next!=null){
            if(currNode.data==currNode.next.data)
                currNode.next=currNode.next.next;
            else
                currNode=currNode.next;
        }
       
    }

    public static void main(String[] args) {

        SLL list=new SLL();

        list.addFirst(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(30);
        list.addLast(40);
        list.print();
        list.removeDuplicate();
        System.out.println("After removing duplicates:");
        list.print();
    }


}
