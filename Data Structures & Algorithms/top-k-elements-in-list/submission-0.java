class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int hash[]= new int[2001];
        for(int i:nums){
            hash[i+1000]++;
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b)->{
               return Integer.compare(b[1],a[1]);
            }
        );
        for(int i=0;i<=2000;i++){
            if(hash[i]>0){
                int temp[]=new int[2];
                temp[0]=i-1000;
                temp[1]=hash[i];
                pq.add(temp);
            }
        }
        int res[]= new int[k];
        int idx=0;
        while(!(pq.isEmpty()) && k>0){
            res[idx++]=pq.poll()[0];
            k--;
        }
        return res;

    }
}
