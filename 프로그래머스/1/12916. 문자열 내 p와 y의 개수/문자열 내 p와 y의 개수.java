class Solution {
    boolean solution(String s) {
        boolean answer = true;
        char[] chars = s.toCharArray();
        int a = 0, b = 0;
        
        for(int i=0;i<chars.length;i++){
            if(chars[i] == 'p' || chars[i]=='P'){
                a += 1;
            } else if (chars[i]=='y' || chars[i]=='Y'){
                b += 1;
            } else {
                continue;
            }
        }
        if( a == b ) {
            answer = true;
        } else {
            answer = false;
        }

        return answer;
    }
}