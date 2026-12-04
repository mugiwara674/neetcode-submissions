class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>>  res = new HashMap<>();
           for(String s:strs){
       char arr[]=s.toCharArray();
       Arrays.sort(arr);
       String temp=new String(arr);
       if(!(res.containsKey(temp))){
        res.put(temp,new ArrayList<>());
       }
       res.get(temp).add(s);
       


           }
           List<List<String>> l = new ArrayList<>();
           for(Map.Entry<String,List<String>> x:res.entrySet()){
            l.add(x.getValue());
           }
           return l;
    }
}
