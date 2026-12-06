package TypeOfMethod;
//without return ,with arguments
public class Method3 {
public void addValues(int a,int b) {
	int sum=a+b;
	System.out.println("sum:" + sum);
}
	public static void main(String[] args) {
		Method3 obj = new Method3();
		obj.addValues(8,5);
		obj.addValues(10, 20);

	}

}
