class Solution {
     public int[] topKFrequent(int[] nums, int k){
        
        Map<Integer,Integer> countMap = new HashMap<>();

        // builds the map with key and values as number of times reapted
        for(int num : nums){
            countMap.put(num, countMap.getOrDefault(num,0)+1);
        }
        List<Integer>[] buckets = new List[nums.length +1];
        for(Map.Entry<Integer,Integer> entry: countMap.entrySet()){
            int key = entry.getKey();
            int freq = entry.getValue();
            if(buckets[freq]==null){
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(key);

        }
        int [] result = new int[k];
        int index =0;
        for( int freq = buckets.length-1; freq>=1 && index < k ; freq-- ){
            if(buckets[freq] !=null){
                for( int num : buckets[freq]){
                    result[index++] = num;
                    if(index==k){
                        return result;
                    }
                }
                
            }
            
        }
        


        return result;
    }
}
