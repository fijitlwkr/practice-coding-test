class Solution {
    public String solution(String str) {
        StringBuilder answer = new StringBuilder();
        boolean isFirst = false;
        // if (str.substring(0, 1).isLowerCase()) {
        if (Character.isLowerCase(str.charAt(0))) {
            answer.append(str.substring(0, 1).toUpperCase());
        } else {
            answer.append(str.substring(0, 1));
        }
        for (int i = 1; i < str.length(); i++) {
            if (str.substring(i, i+1).equals(" ")) {
                isFirst = true;
                answer.append(" ");
                continue;
            }
            if (isFirst) {
                isFirst = false;
                answer.append(str.substring(i, i+1).toUpperCase());
                continue;
            }
            int ascii = (int) str.charAt(i);
            if (ascii >= 65 && ascii < 91) {
                answer.append(str.substring(i, i+1).toLowerCase());
            } else {
                answer.append(str.substring(i, i+1));
            }
            
        }
        return answer.toString();
    }
}