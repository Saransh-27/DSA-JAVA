class Solution {
    public boolean isPowerOfThree(int n) {
        if (n <= 0) return false;
        int start = 0;
        int end = 19;
        while(start <= end){
            int mid = start + (end -start)/2;
            long num = (long) Math.pow(3, mid);
            if(n == num){
                return true;
            }

            if(n > num){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return false;
    }
}