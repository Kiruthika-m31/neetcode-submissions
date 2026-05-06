class Solution {
    public int[] twoSum(int[] nums, int target) {
        int l =0 , n= nums.length, h = n-1;

        int [][] arr = new int[n][2];

        for(int i=0 ;i <n; i++){
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        Arrays.sort( arr, (a,b) -> Integer.compare(a[0], b[0]));

        while( l<h){
            int sum = arr[l][0] + arr[h][0];
            if(sum == target){
                return new int[] {Math.min(arr[l][1], arr[h][1]), Math.max(arr[l][1], arr[h][1])}; 
            }
            else if(sum < target){
                l++;
            }
            else if(sum> target){
                h--;
            }
        }
        
        return new int[]{-1,-1};
    }
}
