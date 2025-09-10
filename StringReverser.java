public class StringReverser {

    public static void main(String[] args) {
        String original = "Hello World";
        String reversed = "";

        System.out.println("Reversing string using a loop...");

        // --- START OF BLOCK TO REPLACE ---
//        for (int i = original.length() - 1; i >= 0; i--) {
//            reversed += original.charAt(i);
//        }
        // --- END OF BLOCK TO REPLACE ---
        reversed=reverseStringRecursive(original);

        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed);
    }
    public static String reverseStringRecursive(String str){
        if (str.length()<=1){
            return str;
        }
            return reverseStringRecursive(str.substring(1))+str.charAt(0);
    }
}