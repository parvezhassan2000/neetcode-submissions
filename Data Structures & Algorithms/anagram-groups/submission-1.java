class Solution {
    public static String sorted(String str){
        char[] s=str.toCharArray();
        Arrays.sort(s);
        
        return new String(s);

    }
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String ,List<String>>hmap=new HashMap<>();
        for(String str:strs){
           String s= sorted(str);
              if(hmap.containsKey(s)){
                 hmap.get(s).add(str);
              }
              else{
                List<String>arr=new ArrayList<>();
                arr.add(str);
                hmap.put(s,arr);
              }
           }
        
        List<List<String>>ans=new ArrayList<>();
        for(List<String> value:hmap.values()){
            ans.add(value);
        }
        return ans;
        }
                // return new ArrayList<>(map.values());
// 
    }

