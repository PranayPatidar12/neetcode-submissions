class Solution {

    public String encode(List<String> strs) {
        List<String> sizes = new ArrayList<>();
        for(int i = 0; i<strs.size(); i++){
            sizes.add(String.valueOf(strs.get(i).length()) + "#" + strs.get(i) + ","); 
        }
        String result = String.join("", sizes);
        return result;
}

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
       

        while(i<str.length()){
             int j = i;
            while(str.charAt(j)!='#'){
                j++;
            }
            int size = Integer.parseInt(str.substring(i,j));
            String word = str.substring(j+1, j+1+size);
            list.add(word);
            i = j+1+size+1;
        }
        return list;
        

        }
    }

