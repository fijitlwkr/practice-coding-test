class Solution {
    public int solution(int[] bandage, int health, int[][] attacks) {
        int answer = health;
        int atckNum = attacks.length;
        int totalTime = attacks[atckNum-1][0];
        // System.out.println(atckNum);
        int continuous = 0;
        int atckIdx = 0;
        for (int t = 1; t <= totalTime; t++) {
            if (t == attacks[atckIdx][0]) {   // 지금이 공격시간이면
                answer -= attacks[atckIdx][1];
                atckIdx++;
                continuous = 0;
            } else {
                // 회복
                answer += bandage[1];
                continuous++;
                if (continuous == bandage[0]) {
                    answer += bandage[2];
                    continuous = 0;
                }
                // continuous++;
            }
            
            // answer 범위 체크
            if (answer > health) {
                answer = health;
            } else if (answer <= 0) {
                return -1;
            }
        }
        return answer;
    }
}