class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Integer.MIN_VALUE;
        for(int ele : piles){
            max = Math.max(max,ele);
        }
        int low = 1;
        int high = max;
        int ans = -1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(hours(mid,piles)<=h){
                high = mid-1;
                ans = mid;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }
    long  hours(int speed,int[] arr){
        long  h = 0;
        for(int ele:arr){
            if(ele%speed == 0) h+=ele/speed;
            else h+=(ele/speed+1);
        }
        return h;
    }
}