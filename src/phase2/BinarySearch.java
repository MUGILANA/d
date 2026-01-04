package phase2;

public class BinarySearch {
	public static void main(String[] args) {
		int[] arr = {1,3,5,7,9};
	    int target = 7;
	    int left=0;
	    
	    int right= arr.length-1;
	    		
	    while(left<=right) {
	    	int mid=(left+right)/2;
	    	if(arr[mid]==target) {
	    		System.out.print(arr[mid]+"");
	    		break;
	    	}
	    	if(mid<target) left=mid+1;
	    	else if(mid>target) right =mid-1;
	    	else right--;
	    	
	    }
	}
	
}
