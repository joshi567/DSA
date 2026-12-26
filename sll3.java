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
    
    void insertPos(int pos,int data){
          Node ne=new Node(data);
          if(pos==1){
            ne.next=head;
            head=ne;
          }
          else{
            Node temp=head;
            for(int i=1;i<pos-1;i++){
                  temp=temp.next;
            }
            ne.next=temp.next;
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
        int pos=sc.nextInt();
        int data=sc.nextInt();
        list.insertPos(pos,data);
        list.display();
        System.out.println();
    }
}
    
