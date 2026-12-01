class Solution {
    public int pivotInteger(int n) {
      int[] prefix = new int[n];
      int[] suffix = new int[n];
      int k =1;
      prefix[0]=k;
      for(int i =1;i<prefix.length;i++)
      {
        k++;
        prefix[i]=prefix[i-1]+k;
      } 
      int l =n;
      suffix[suffix.length-1]=l;

      for(int i =suffix.length-2;i>=0;i--)
      {
        l--;
        suffix[i]=suffix[i+1]+l;
      } 
      for(int i = 0;i<prefix.length;i++)
      {
        if(prefix[i]==suffix[i])
        {
            return i+1;
        }
      } 
      return -1;
    }
}