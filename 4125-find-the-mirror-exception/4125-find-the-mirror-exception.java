class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer>set=new HashSet<Integer>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        for(int i=0;i<n;i++){
            if(!set.contains(reverse(nums[i])))
            return nums[i];
        }
            return -1;
    }
    int reverse(int a){
        int temp=0;
        int b=0;

        while(a>0){
             temp=a%10;
             b=b*10+temp;
            a=a/10;
        }
        return b;
    }
}