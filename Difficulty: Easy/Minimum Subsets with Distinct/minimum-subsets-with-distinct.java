class Solution {
    public int minSubsets(int[] arr) {
     Map  <Integer,Integer> freq = new HashMap<>();
     int max=1;
     for(int i=0;i<arr.length;i++)
     {
         freq.put(arr[i],freq.getOrDefault(arr[i],0)+1);
         max=Math.max(max,freq.get(arr[i]));
     }
     return max;
    }
}