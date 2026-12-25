class Solution {
    public int removeDuplicates(int[] arr) {

        int[] temp = new int[arr.length];
        int k = 0;

        for (int i = 0; i < arr.length; i++) {

            if (k == 0 || arr[i] != temp[k - 1]) {
                temp[k] = arr[i];
                k++;
            }
        }

        for (int i = 0; i < k; i++) {
            arr[i] = temp[i];
        }

        return k;
    }
}