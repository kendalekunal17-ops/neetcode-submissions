class Solution {
    public boolean isAnagram(String s, String t) {
        char[] arr = t.toCharArray();
        Arrays.sort(arr);
        char[] arr1 = s.toCharArray();
        Arrays.sort(arr1);
        String empty = "";
        String empty1 = "";
        for (int i = 0; i < arr.length; i++) {
            empty = empty + arr[i];
        }

        for (int i = 0; i < arr1.length; i++) {
            empty1 = empty1 + arr1[i];
        }

        if (empty.equals(empty1)) {
            return true;
        }
        return false;
    }
}
