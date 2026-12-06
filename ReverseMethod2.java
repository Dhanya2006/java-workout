package TypeOfMethod;
import java.util.Scanner;
public class ReverseMethod2 {
	public int reverseNumber(int n) {
		int rev=0;
		while(n>0) {
			int rem = n%10;
			rev = rev*10+rem;
			n=n/10;
		}
		return rev;
	}

	public static void main(String[] args) {
		//with using input from the user
		/*...Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int result=obj.reverseNumber(num);
		System.out.println(result);.....*/
		ReverseMethod2 obj=new ReverseMethod2();
		System.out.println("reverse the 1234:"+obj.reverseNumber(1234));
		System.out.println("reverse the 3456:"+obj.reverseNumber(3456));
		

	}

}
