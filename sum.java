
import java.util.*;

class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(candidates);

        backtrack(candidates, target, 0, new ArrayList<>(), ans);

        return ans;
    }

    private void backtrack(int[] candidates, int target, int index,
                           List<Integer> current,
                           List<List<Integer>> ans) {

        // Target achieved
        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for (int i = index; i < candidates.length; i++) {

            // No need to check bigger elements
            if (candidates[i] > target) {
                break;
            }

            // Choose the current number
            current.add(candidates[i]);

            // Same index: number can be reused
            backtrack(candidates, target - candidates[i],
                      i, current, ans);

            // Backtrack: remove the last chosen number
            current.remove(current.size() - 1);
        }
    }
}
