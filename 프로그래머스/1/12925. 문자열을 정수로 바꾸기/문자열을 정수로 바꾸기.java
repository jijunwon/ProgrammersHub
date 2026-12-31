class Solution {
    public int solution(String s) {
        int answer = 0;
        boolean strInt = (1<=s.length()&&s.length()<=5);
        
        if(strInt){
            
            answer = Integer.parseInt(s);
            System.out.printf("%d", answer);
        }
        return answer;
    }
}