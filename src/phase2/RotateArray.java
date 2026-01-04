package phase2;

public class RotateArray {
	
	
	public static void reverse(int [] arr , int start,int end) {
		
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}
	 public static void main(String[] args) {
	        int[] arr = {1,2,3,4,5};
	        int k = 2;
	       reverse(arr,0,arr.length-1);
	       reverse(arr,0,k-1);
	       reverse(arr,k,arr.length-1);
	       
	       for (int i = 0; i < arr.length; i++) {
			System.out.print
			(arr[i]+"");
		}
	        
	        
	
	 
	 }

}


/*
arr = [1,2,3,4,5] ,5 4 3 2 1  ,  4 5 3 2 1 ,4 5 1 2 3
k = 2
Output → [4,5,1,2,3]

*/