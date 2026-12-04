class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for(int i:nums)s.add(i);
        int max=0;
        for(int i:s){
            int c=1;
            int k=i;
            if(!(s.contains(k-1))){
                while(s.contains(k+1)){
                
c++;
k++;
            }
            }
            max=Math.max(max,c);
        }
        return max;
        
    }
}
