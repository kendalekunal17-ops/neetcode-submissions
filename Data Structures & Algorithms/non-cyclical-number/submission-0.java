class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();

        int square = 0;
        while (n != 1) {

            while (n != 0) {
                int ans = n % 10;
                n = n / 10;
                square = square + ans * ans;
            }
            n = square;
            if (set.contains(square)) {
                return false;

            } else {
                set.add(square);
            }
            square = 0;

        }

        return true;
    }
}
