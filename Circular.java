package DSA;
class Node1{
	int data;
	Node next;
	Node(int data){
		this.data=data;
	}
}
class CircularLinkedList{
	Node head;
	Node tail;
	void insertAtBegining(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			tail=newNode;
			tail.next=head;
			return;
		}
		newNode.next=head;
		head=newNode;
		tail.next=head;
	}
	void insertAtEnding(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			tail=newNode;
			tail.next=head;
			return;
		}
		tail.next=head;
		head=newNode;
		tail.next=head;
		}
	void display() {
		if(head==null){
			System.out.print("list is empty");
			return;
		}
		Node temp=head;
		do {
			System.out.print(temp.data+"->");
			temp=temp.next;
	}
		while(temp!=head);
			System.out.print("connected with head");
		}
}
public class Circular {

	public static void main(String[] args) {
		CircularLinkedList cll = new CircularLinkedList();
		cll.insertAtBegining(10);
		cll.insertAtBegining(20);
		cll.insertAtBegining(30);
		cll.insertAtBegining(40);
		cll.insertAtBegining(50);
		cll.display();

	}

}
