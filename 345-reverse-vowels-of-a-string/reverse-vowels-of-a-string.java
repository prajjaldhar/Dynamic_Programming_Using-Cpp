
class Solution {
    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        String vowels = "aeiouAEIOU";

        while (left < right) {

            // Find vowel from left
            while (left < right && vowels.indexOf(arr[left]) == -1) {
                left++;
            }

            // Find vowel from right
            while (left < right && vowels.indexOf(arr[right]) == -1) {
                right--;
            }

            // Swap vowels
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }
}
