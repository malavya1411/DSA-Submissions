class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character, Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        StringBuilder sa= new StringBuilder(p);
        if (s.length() < p.length()) {
            return list;
        }
        for(int i=0; i<sa.length(); i++){
            map.put(sa.charAt(i),map.getOrDefault(sa.charAt(i),0)+1);
        }
        int length = sa.length();
        sa.delete(0,sa.length());
        sa.append(s);
        for(int j=0; j<length; j++){
                map.put(sa.charAt(j),map.getOrDefault(sa.charAt(j),0)-1);
        }
        for(int i=0; i<=sa.length()-length;i++){
            int su =0;
            Set<Character> keys = map.keySet();
            for(Character si: keys){
                if(map.get(si)!=0){
                    su = 1;
                }
            }
            if(su==0){
                list.add(i);
            }
            if(i+length<sa.length()){
                map.put(sa.charAt(i),map.get(s.charAt(i))+1);
                map.put(sa.charAt(i+length),map.getOrDefault(sa.charAt(i+length),0)-1);
            }
        }
        return list;
    }
}