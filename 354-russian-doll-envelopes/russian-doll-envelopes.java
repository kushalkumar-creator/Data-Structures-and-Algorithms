class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes,(a,b) -> (a[0]!=b[0] ? Integer.compare(a[0],b[0]):Integer.compare(b[1],a[1]))); // if first ele is different from another array first ele then it is sorting in ascending order , other if both elements are same , then it is sorting based on second element and in descending fashion
        ArrayList<Integer> ans = new ArrayList<>();
        for(int []a : envelopes){
            int ele = a[1]; // a has only 2 elements ex - {5,6} , that's why we are taking second element.
            if(ans.size()==0 || ele>ans.get(ans.size()-1)) ans.add(ele);
            else{
                replaceTheLowerBound(ele,ans);
            }
        }
        return ans.size();
    }
    void replaceTheLowerBound(int ele, ArrayList<Integer> ans){
        int low = 0;
        int high = ans.size()-1;
        int lowerBound = -1;
        while(low<=high){
            int mid = (low+high)/2;
            if(ans.get(mid)>=ele){
                lowerBound = mid;
                high=mid-1;
            }
            else low = mid+1;
        }
        ans.set(lowerBound,ele);
    }
}