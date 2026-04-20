#include <string>
#include <vector>
#include <algorithm>

using namespace std;

int solution(vector<int> arr) {
    sort(arr.begin(), arr.end());
    int answer = 0;
    int max_cnt = 0;
    bool isFound = false;
    while(!isFound) {
        max_cnt++;
        for (auto it = arr.rbegin() + 1; it < arr.rend(); it++) {
            if ((max_cnt * arr.back()) % *it != 0) {
                break;
            } else {
                if (it == arr.rend() - 1) isFound = true;
            }
        }
    }
    answer = arr.back() * max_cnt;
    return answer;
}