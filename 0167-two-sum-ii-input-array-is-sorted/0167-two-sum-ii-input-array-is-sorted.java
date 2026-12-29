class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] result = null;
        int a = 0, b = numbers.length-1;
        while (a < b) {
            if ((numbers[a] + numbers[b]) < target) {
                a++;
            } else if ((numbers[a] + numbers[b] > target)) {
                b--;
            } else if ((numbers[a] + numbers[b]) == target) {
                result = new int[2];
                result[0] = a+1;
                result[1] = b+1;
                return result;
            }
        }
        if (result == null) {
            return null;
        } else return result;
    }
    
}