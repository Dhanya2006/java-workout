package TypeOfMethod;
//with return type without argument
public class Method1 {
	public int addValue() {
		int a=5;
		int b=8;
		int sum=a+b;
		return sum;
	}
	
	public static void main(String[] args) {
		Method1 obj=new Method1();
		int res=obj.addValue();
		System.out.println(res);

	}

}
