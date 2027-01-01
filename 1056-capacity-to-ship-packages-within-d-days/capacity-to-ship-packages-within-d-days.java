class Solution {
    public int shipWithinDays(int[] arr, int d) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int num : arr){
            sum+=num;
            max = Math.max(max,num);
        }
        int low = max;
        int high = sum;
        int ans = -1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(days(mid,arr) <= d){
                high = mid-1;
                ans = mid;
            }
            else low = mid+1;
        }
        return ans;
    }
    static int days(int capacity, int[] arr){
        int days = 0;
        int c = capacity;
        for(int ele : arr){
            if(c>=ele){
                c -= ele;
            }
            else{
                days++;
                c = capacity - ele;
            }
        }
        days++;
        return days;
    }
}





