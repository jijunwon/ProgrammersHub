class Solution {
    public long[] solution(int x, int n) {
        boolean b = (-10000000 <=x ) && (x <= 10000000 ) && (0 < n ) && (n <= 1000);
        long[] answer = {};
        answer = new long[n];
        if(b) {
            for(int i = 1; i <= n; i++) {
                answer[i-1] = (long)x * i;
            }
        }
        return answer;
    }
}