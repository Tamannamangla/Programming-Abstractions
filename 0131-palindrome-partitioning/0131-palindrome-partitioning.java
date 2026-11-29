
class Solution {

    public List<List<String>> partition(String s) {

        List<List<String>> ans = new ArrayList<>();
        List<String> temp = new ArrayList<>();

        solve(0, s, temp, ans);

        return ans;
    }

    void solve(int index, String s, List<String> temp,
               List<List<String>> ans) {

        // Entire string partitioned
        if (index == s.length()) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = index; i < s.length(); i++) {

            String sub = s.substring(index, i + 1);

            if (isPalindrome(sub)) {

                temp.add(sub);

                solve(i + 1, s, temp, ans);

                // Backtrack
                temp.remove(temp.size() - 1);
            }
        }
    }

    boolean isPalindrome(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
