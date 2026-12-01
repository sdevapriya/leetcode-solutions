class Solution {
    public int findKthPositive(int[] arr, int k) {
        int j=1;
        int count = 0;
        int res =0;
       for(int i =0;i<arr.length;i++)
       {
            
            if(arr[i]!=j)
            {
                i=i-1;
                count++;
                j++;
            }
            else
            {
                j++;
            }
            if(count==k)
            {
                return j-1;
            }
       }
       if(count<k)
       {
          int rem = k-count;
          res = rem+arr[arr.length-1];   
       }
       return res;
    }
}