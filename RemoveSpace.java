package String;
public class RemoveSpace {
	public static void main(String[] args) {
		//approch -1 using replace
		String str ="how are you?";
		String strreplace=str.replace(" ",""); 
		System.out.println("After removing space:" + strreplace);
		//approch -2 using for loop
		String newString=" ";
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch !=' ') {
				newString = newString + ch;
			}
		}
		System.out.println("After remove space(for loop):" + newString);
	}
}
