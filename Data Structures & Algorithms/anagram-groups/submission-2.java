class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> wordMap = new HashMap<>();
        
        for (String s: strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);

            String sorted = new String(chars);



            if (!wordMap.containsKey(sorted)){
                wordMap.put(sorted, new ArrayList<>());
            }
            wordMap.get(sorted).add(s);
        }

        return new ArrayList<>(wordMap.values());



        
    }
}
