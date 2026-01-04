package phase2;

public class SecondLargest {

	public static void main(String[] args) {
		int[] arr = {10, 5, 20, 8};
		int large=Integer.MIN_VALUE,second=large;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>large) {
				second =large;
				large=arr[i];
			}
			else if(arr[i]>second && large !=arr[i])
				second=arr[i];
		}
		System.out.println(second);
	}
}
