class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int answer = 0;

        for (int i = 0; i < schedules.length; i++) {
            int h = schedules[i] / 100;
            int m = schedules[i] % 100 + 10;
            if (m >= 60) {
                h += 1;
                m -= 60;
            }
            int limitTime = h * 100 + m;

            boolean isSuccess = true;

            for (int j = 0; j < timelogs[i].length; j++) {
                int dayIdx = (startday - 1 + j) % 7;

                if (dayIdx == 5 || dayIdx == 6) {
                    continue;
                }

                if (timelogs[i][j] > limitTime) {
                    isSuccess = false;
                    break;
                }
            }

            if (isSuccess) {
                answer++;
            }
        }

        return answer;
    }
}
