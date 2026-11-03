import java.util.*;
import java.io.*;

class Solution {
    int ans = 0;
    
    public int solution(int[] numbers, int target) {      
        dfs(0, 0, 0, numbers, target);
        return ans;
    }
    
    public void dfs(int cnt, int cur, int idx, int[] numbers, int target){     
        if(cnt == numbers.length){
            if(cur == target){
                ans++;
            }
            return;
        }
        
        int plus = cur + numbers[idx];
        int minus = cur - numbers[idx];
        int nextCnt = cnt + 1;
        int nextIdx = idx + 1;
        
        dfs(nextCnt, plus, nextIdx, numbers, target);
        dfs(nextCnt, minus, nextIdx, numbers, target);
    }
}