package PRACTICE;

public class removedup {
	public static void main(String[] args) {
		String s="programming";
		String res="";
		char [] ch=s.toCharArray();
		for (int i = 0; i < s.length(); i++) {
			boolean unique=true;
			for(int j=0;j<i;j++) {
				if(ch[i]==ch[j]) {
					unique=false;
					break;
				}
			}
			if(unique) res+=ch[i];
		}

System.out.println(res);}

}
