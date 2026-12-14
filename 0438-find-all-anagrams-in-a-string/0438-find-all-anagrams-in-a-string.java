class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> al = new ArrayList<>();
        if(s.length() < p.length()){ return al;}
        int fp [] = new int[26];
        int fs [] = new int [26];
        for(int i = 0; i < p.length() ; i++){
            fp[p.charAt(i) - 'a']++;
            fs[s.charAt(i) - 'a']++;
        }
        for(int i = 0 ; i < s.length() - p.length() ; i++){
            if(Arrays.equals(fs,fp)){al.add(i);}
            fs[s.charAt(i+(p.length()))-'a']++;
            fs[s.charAt(i)-'a']--;
        }
        if(Arrays.equals(fs,fp)){ al.add(s.length() - p.length());}
        return al;
    }
}