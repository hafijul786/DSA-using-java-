
class Solution {

    public static void main(String[] args) {
        int digits[] = {1, 2, 5};
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum = sum * 10 + digits[i];

        }
        sum += 1;
        String str = String.valueOf(sum);   // Convert number to string
        int[] arr = new int[str.length()];

        for (int i = 0; i < str.length(); i++) {
            arr[i] = str.charAt(i) - '0';  // Convert each char to int
        }

         for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);

        }
        

    }
}
