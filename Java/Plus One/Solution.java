class Solution {
    public int[] plusOne(int[] digits) {
        int a = digits.length - 1;
        int carry = 1;
        while(a >= 0 && carry == 1) {
            int sum = digits[a] + carry;
            digits[a] = sum % 10;
            carry = sum / 10;
            a--;
        }
        if(carry == 1) {
            int[] newDigits = new int[digits.length + 1];
            newDigits[0] = 1;
            for(int i = 0; i < digits.length; i++) {
                newDigits[i + 1] = digits[i];
            }
            return newDigits;
        }
        return digits;
    }
}