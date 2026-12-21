class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> result = new HashMap();
        for(String str : strs){
            String frequencyString = getFrequencyString(str);
            if(result.containsKey(frequencyString)){
                result.get(frequencyString).add(str);
            }else{
                List<String> strList = new ArrayList<>();
                strList.add(str);
                result.put(frequencyString, strList);
            }
        }
        return new ArrayList<>(result.values());
    }
}


private String getFrequencyString(String str){
    int[] frequency = new int[26];

    for(char c :str.toCharArray()){
        frequency[c - 'a']++;
    }

    StringBuilder frequencyString = new StringBuilder("");
    char c= 'a';
    for(int i : frequency){
        frequencyString.append(c);
        frequencyString.append(i);
        c++;
    }
    return frequencyString.toString();
}