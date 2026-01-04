package phase2;

public class STAR {
public static void main(String[] args) {
//	 // 1. Reverse String
//    System.out.println(reverseString("hello"));
//
//    // 2. Palindrome
//    System.out.println(isPalindrome("madam"));
//
//    // 3. Character Frequency
//    countFrequency("banana");
//
//    // 4. Remove Duplicate Characters
//    System.out.println(removeDuplicates("programming"));
//
//    // 5. First Non-Repeating Character
//    System.out.println(firstNonRepeating("swiss"));
//
//    // 6. Check Anagram
//    System.out.println(isAnagram("listen", "silent"));
//
//    // 7. Reverse Words in Sentence
//    System.out.println(reverseWords("I am Anantha"));
//
//    // 8. Largest & Smallest
//    largestSmallest(new int[]{10, 5, 99, 2, 8});
//
//    // 9. Sum of Array
//    System.out.println(sumArray(new int[]{1,2,3,4}));
//
//    // 10. Missing Number
//    System.out.println(findMissing(new int[]{1,2,4,5}, 5));
//
//    // 11. Move Zeros to End
//    int[] moved = moveZeros(new int[]{0,1,0,3,12});
//    System.out.println(Arrays.toString(moved));
//
//    // 12. Duplicate Elements
//    findDuplicates(new int[]{1,2,3,2,1,5});
//
//    // 13. Prime Number
//    System.out.println(isPrime(29));
//
//    // 14. Fibonacci Series
//    fibonacci(7);
//
//    // 15. Second Largest
//    System.out.println(secondLargest(new int[]{10,20,4,6,99,8}));
//
//    // 16. Count Vowels & Consonants
//    countVowels("Anantha");
//
//    // 17. Star Pattern
//    starPattern(5);
//
//    // 18. Two Sum
//    int[] res = twoSum(new int[]{2,7,11,15}, 9);
//    System.out.println(res[0] + "," + res[1]);
//
//    // 19. Longest Word
//    System.out.println(longestWord("Java is super powerful"));
//
//    // 20. Balanced Parentheses
//    System.out.println(isBalanced("{[()]}"));

	int n=7;
	for(int i=0;i<n;i++) {
        int question =(int)(Math.random()*20)+1;
        switch(question) {
            case 1:  System.out.println(" 1. Reverse a String");   break;
            case 2:  System.out.println(" 2. Check Palindrome String");   break;
            case 3:  System.out.println(" 3. Count frequency of characters in a string"); break;
            case 4:  System.out.println(" 4. Remove duplicate characters from string");  break;
            case 5:  System.out.println(" 5. Find first non-repeating character");  break;
            case 6:  System.out.println(" 6. Check if two strings are anagrams");   break;
            case 7:  System.out.println("￿ 7. Reverse words in a sentence"); break;
            case 8:  System.out.println(" 8. Find largest & smallest in array"); break;
            case 9:  System.out.println("9. Sum of array elements");  break;
            case 10: System.out.println(" 10. Find missing number in array");   break;
            case 11: System.out.println(" 11. Move zeros to end of array"); break;
            case 12: System.out.println(" 12. Find duplicate elements in array"); break;
            case 13: System.out.println(" 13. Check prime number"); break;
            case 14: System.out.println(" 14. Fibonacci series"); break;
            case 15: System.out.println(" 15. Second largest number in array");  break;
            case 16: System.out.println("16. Count vowels & consonants");  break;
            case 17: System.out.println(" 17. Print star patterns"); break;
            case 18: System.out.println(" 18. Two Sum Problem\r\n"
            		+ "Input: [2,7,11,15], target=9 → Output: {0,1}");  break;
            case 19: System.out.println("19. Longest word in a sentence");  break;
            case 20: System.out.println("￿ 20. Balanced parentheses");    break;
            default: System.out.println("Out of range"); break;
        

        
        }
	}
    }
}
