// Last updated: 12/18/2026, 1:49:25 PM
1class Solution {
2    public void wiggleSort(int[] nums) {
3        int n=nums.length;
4        int[] a = nums.clone();
5        Arrays.sort(a);
6        int l=(n-1)/2;
7        int r=n-1;
8        for(int i=0;i<n;i++){
9            if(i%2==0)
10            nums[i]=a[l--];
11            else
12            nums[i]=a[r--];
13        }
14        
15    }
16}