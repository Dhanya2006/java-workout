package DSA;
class Node{
    int data;
    Node prev,next;
    Node(int d){
        data=d;
        prev=null;
        next=null;
    }
}
class doublylinkedlist{
    Node head,tail;
    void insert(int d){
        Node newNode=new Node(d);
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode;
    }
    void printForward(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"<->");
            temp=temp.next;
        }
        System.out.println("Null");
    }
    void printBackward(){
        Node temp=tail;
        while (temp!=null){
            System.out.print(temp.data+"<->");
            temp=temp.prev;

        } 
        System.out.println("Null");
          
    }
// void insertBegin(int d){
//     Node newNode= new Node(d);
//     if(head==null){
//         head=tail=newNode;
//         return;
//     }
//     newNode.next=head;
//     head.prev=newNode;
//     head=newNode;
// }
// void insertMiddle(int d,int pos){

// }
}

public class Insert {

	public static void main(String[] args) {
		  doublylinkedlist list=new doublylinkedlist();
          list.insert(10);
          list.insert(20);
          list.insert(30);
          list.insert(40);
          System.out.println("Forward");
          list.printForward();
          System.out.println("Backward");
          list.printBackward();

	}

}
