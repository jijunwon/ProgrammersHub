class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int answer = 0;

        // 1. 직원 수만큼 반복
        for (int i = 0; i < schedules.length; i++) {
            // 출근 인정 시각 계산 (+10분)
            int h = schedules[i] / 100;
            int m = schedules[i] % 100 + 10;
            if (m >= 60) {
                h += 1;
                m -= 60;
            }
            int limitTime = h * 100 + m;

            boolean isSuccess = true; // 상품 수령 가능 여부

            // 2. 일주일(7일) 출근 기록 확인
            for (int j = 0; j < timelogs[i].length; j++) {
                // 요일 인덱스 계산 (0:월 ~ 4:금, 5:토, 6:일)
                int dayIdx = (startday - 1 + j) % 7;

                // 토요일(5), 일요일(6)은 검사 패스
                if (dayIdx == 5 || dayIdx == 6) {
                    continue;
                }

                // 평일에 인정 시각보다 늦게 출근했다면 실패 처리 후 반복 종료
                if (timelogs[i][j] > limitTime) {
                    isSuccess = false;
                    break;
                }
            }

            // 일주일 동안 지각하지 않았으면 카운트 증가
            if (isSuccess) {
                answer++;
            }
        }

        return answer;
    }
}
