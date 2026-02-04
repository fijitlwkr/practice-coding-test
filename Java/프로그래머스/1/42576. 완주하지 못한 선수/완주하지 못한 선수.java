import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        Arrays.sort(participant);
        Arrays.sort(completion);
        int pNum = participant.length;
        for (int i = 0; i < pNum; i++) {
            if (i == pNum - 1) {
                answer = participant[i];
                break;
            } 
            if (!participant[i].equals(completion[i])) {
                answer = participant[i];
                break;
            }
        } 
        return answer;
    }
}