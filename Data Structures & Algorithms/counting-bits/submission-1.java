/**
 * @author: Rezvee Rahman
 * @date:   12/06/2026
 *
 * @detail: Yet another annoying problem..
 *
 */

class Solution {
    /* Multi-thread this shit because we are adding mumbers with no interference */
    private int[] resultArr;
    /* I would put volatile but... Not needed */

    public int[] countBits(int n) {
        int   i;

        resultArr = new int[n + 1];
        for (i = 0; !(i > n); i++)
            new Thread(new CtrBitHelper(i)).run();

        return (resultArr);
    }


    private class CtrBitHelper implements Runnable {
        private int val;

        public CtrBitHelper(int v) {
            val = v;
        }

        @Override
        public void run() {
            char[] binRep;
            int    countOnes;

            binRep = Integer.toBinaryString(val).toCharArray();
            countOnes = 0;
                for (char digit : binRep) {
                    if (digit == '1')
                        countOnes++;
                resultArr[val] = countOnes;
            }
        }

    }

    /**
     * This method is responsible for counting ones 
     */
    private void countOnes(final int number) {

    }
}
