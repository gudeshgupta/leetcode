class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n=names.length;
       
        TreeMap<Integer,String> map = new TreeMap<>(Comparator.reverseOrder());
        for(int i=0;i<n;i++){
            map.put(heights[i],names[i]);
        }

        int i=0;
        for(String key:map.values()){
            names[i++]=key;
        }

        return names;
    }
}