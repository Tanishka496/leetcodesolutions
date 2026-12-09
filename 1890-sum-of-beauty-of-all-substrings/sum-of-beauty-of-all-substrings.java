class Solution {
    public int beautySum(String s) 
    {
        int n = s.length();
        int ans=0;

        for(int i=0;i<n;i++)
        {
            int [] frq = new int [26];

            for(int j=i;j<n;j++)
            {
                frq[s.charAt(j) -'a']++;
                int minFrq=Integer.MAX_VALUE;
                int maxFrq=0;

                for(int f:frq)
                {
                    if(f>0)
                    {
                        minFrq=Math.min(minFrq,f);
                        maxFrq=Math.max(maxFrq,f);
                    }
                }
                ans+=(maxFrq-minFrq);

            }
        }
        
        return ans;
    }
}