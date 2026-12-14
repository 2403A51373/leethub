class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> ss = new Stack<>();
        Stack<Character> tt = new Stack<>();
        int i =  0;
        int j = 0;
        while(i<s.length()){
            char ch = s.charAt(i);
            if(ch == '#'){
                if(ss.isEmpty()){   i++; continue;    }
                else{ss.pop();}
            }
            else{ss.push(ch);}
            i++;
        }
        while(j<t.length()){
            char ch = t.charAt(j);
            if(ch == '#'){
               if(tt.isEmpty()){    j++; continue;  }
               else{tt.pop();}
            }
            else{tt.push(ch);}
            j++;
        }
        
        return ss.equals(tt);
    }
}