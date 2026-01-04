package PRACTICE;

public class reverse {
	public static void main(String[] args) {
		String s="logesh";
		if(reverseString(s))
		System.out.println("it is palindrome");
		else
		System.out.println("not palindrome");
	}

	public static boolean reverseString(String s) {
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			
			rev+=s.charAt(i);
		}
		
		return rev.equals(s);
	}

}
