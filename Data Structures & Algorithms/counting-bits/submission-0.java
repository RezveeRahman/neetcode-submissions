/**
 * @author: Rezvee Rahman
 * @date:   12/06/2026
 *
 * @detail: Yet another annoying problem..
 *
 */


class Solution {
    public int[] countBits(int n) {
        /* Multi-thread this shit because we are adding mumbers with no interference */
        int[] resultArr;
        int   i;

        resultArr = new int[n + 1];
        for (i = 0; !(i > n); i++)
            resultArr[i] = countOnes(i);

        return (resultArr);
    }



    /**
     * This method is responsible for counting ones 
     */
    private int countOnes(int i) {
        char[] binRep;
        int    countOnes;

        binRep = Integer.toBinaryString(i).toCharArray();
        countOnes = 0;
        for (char digit : binRep) {
            if (digit == '1')
                countOnes++;
        }

        return (countOnes);
    }
}
