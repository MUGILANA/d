package phase2;

public class MoveZero {
	public static void main(String[] args) {
		int [] arr= {0,1,2,0,3,4,0};
		int x=0;
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]!=0) {
				arr[x++]=arr[i];
			}
			
		}
		while(x<arr.length) {
			arr[x++]=0;
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		
	}

}
