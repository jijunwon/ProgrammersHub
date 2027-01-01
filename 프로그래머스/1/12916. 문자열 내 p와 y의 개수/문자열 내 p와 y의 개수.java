class Solution {
    boolean solution(String s) {
        boolean answer = true;
        int count = 0;
        String us = s.toUpperCase();
        
        for(int i=0; i < us.length(); i++){
            if(us.charAt(i) == 'P'){
                count++;
            } else if(us.charAt(i)=='Y') {
                count--; 
            } else {
                continue;
            }
        }
        answer = count == 0;
        
        return answer;
    }
}