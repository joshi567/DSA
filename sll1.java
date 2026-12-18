import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class Sll{
      Node head=null;
      void insertEnd(int data){
      Node ne=new Node(data);
      if(head==null){
        head=ne;
      }
      else{
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=ne;
      }
    }
    void display(){
        if(head==null){
            System.out.print("list empty");
        }
        else{
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
    }
}
class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Sll list=new Sll();
        for(int i=0;i<n;i++){
             int data=sc.nextInt();
             list.insertEnd(data);
        }
        list.display();
    }
}
    
