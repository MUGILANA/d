package PRACTICE;

public class sumprblm {
    public static void main(String[] args) {
        int[] arr = {7, 7, 11, 15};
        int target = 14;
        String res = sumof(arr, target);
        System.out.println(res);
    }

    public static String sumof(int[] arr, int target) {
int i=0;
        while(i < arr.length - 1) {
            if (arr[i] + arr[i + 1] == target) {
                System.out.println("Found");
                System.out.println("Index " + i + " : " + arr[i]);
                System.out.println("Index " + (i + 1) + " : " + arr[i + 1]);
                return "found";
            }
            i++;
        }
        return "not found"; 
    } 
}
