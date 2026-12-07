class Solution {
    public int hammingWeight(int n) {
        char[] binRep;
        int    oneCount;

        binRep = Integer.toBinaryString(n).toCharArray();
        oneCount = 0;
        for (char c : binRep) {
            if (c == '1') {
                oneCount++;
            }
        }

        return (oneCount);
    }
}
