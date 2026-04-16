#include <string>
#include <vector>

using namespace std;

vector<int> solution(int brown, int yellow) {
    vector<int> answer;
    // yellow를 한줄씩 늘려본다.
    int ymid = (yellow%2 == 0) ? yellow/2 : yellow/2 + 1;
    for (int i = 1; i <= ymid; i++) {
        if (yellow % i != 0) continue;
        int y_h = i;
        int y_w = yellow / i;
        if (brown == 2*y_h + 2*y_w + 4) {
            answer.push_back(y_w+2);
            answer.push_back(y_h+2);
            break;
        }
    }
    return answer;
}