package phase2;

public class MissingNumber {
	public static void main(String[] args) {
		 int[] arr = {1, 2, 4, 5};
		 int n=arr.length+1, exp=n*(n+1)/2 ,sum=0;
		 for(int i=0;i<arr.length;i++) {
			 sum+=arr[i];
		 }
		 System.out.println(exp-sum);
		 
	}

}
