package phase1;

public class Max_Min {
	public static void main(String[] args) {
		 int[] arr = {7, 3, 9, 2, 6};
		 int max=Integer.MIN_VALUE;
		 int min=Integer.MAX_VALUE;
		 for(int i=0;i<arr.length;i++) {
			 if(arr[i]>max) max=arr[i];
			 if(arr[i]<min) min=arr[i];
		 }
		 System.out.println(max+" "+min);
	}

}
//count of an array
//sum of aan array
//linear seaarch