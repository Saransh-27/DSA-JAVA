class Solution {
    public int nextGreaterElement(int n) {
        char[] arr = String.valueOf(n).toCharArray();
        int pivot = -1;
        int nextPivot = -1;
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < arr[i + 1]) {
                pivot = i;
                break;
            }
        }

        if (pivot == -1)
            return -1;
        for (int i = arr.length - 1; i > pivot; i--) {
            if (arr[i] > arr[pivot]) {
                nextPivot = i;
                break;
            }
        }

        if (nextPivot == -1)
            return -1;
        char temp = arr[pivot];
        arr[pivot] = arr[nextPivot];
        arr[nextPivot] = temp;

        int left = pivot + 1;
        int right = arr.length - 1;

        while (left < right) {
            char temp1 = arr[left];
            arr[left] = arr[right];
            arr[right] = temp1;

            left++;
            right--;
        }

        long result = Long.parseLong(new String(arr));
        return result > Integer.MAX_VALUE ? -1 : (int) result;
    }
}