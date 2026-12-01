class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       Map<Integer,Integer> map = new HashMap<>();
       for(int n : nums){
        map.put(n,map.getOrDefault(n,0)+1);
       }
        int[] res = new int[k];
        
        for(int i = 0;i<k;i++){
            int maxFreq = 0 , maxNum = 0 ;
            for(Map.Entry<Integer,Integer> e: map.entrySet()){
                if(e.getValue()> maxFreq){
                    maxFreq = e.getValue();
                    maxNum = e.getKey();
                }
            }
            res[i] = maxNum;
            map.remove(maxNum);
        }
        return res ;
       }
    }

