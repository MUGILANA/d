public class balaenc{

    public static boolean isBalanced(String str) {

        while (str.contains("()") || str.contains("{}") || str.contains("[]")) {
            str = str.replace("()", "")
                     .replace("{}", "")
                     .replace("[]", "");
        }

        return str.isEmpty();
    }

    public static void main(String[] args) {
        String str = "{[()]}";
        System.out.println(isBalanced(str));
    }
}


