#include <vector>
#include <set>

using namespace std;

int solution(vector<int> nums)
{
    int answer = 0;
    int n = nums.size(); 
    set<int> num_set;
    for (int num : nums) {
        num_set.insert(num);
    }
    answer = num_set.size() > n/2 ? n/2 : num_set.size();
    
    return answer;
}