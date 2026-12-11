/**
 * @author: Rezvee Rahman
 * @date:   12/11/2026
 *
 * @details: My implementation of mathematical power.
 *
 */

class Solution {
    public double myPow(double x, int n) {
        boolean negative;
        boolean overflow;
        Double  theBase;
        Double  theResult;
        int     expo;
        int     i;

        theBase = x;
        /* 0? Return 1 always, it doesn't matter. */
        if (n == 0) {
            return (1.0);
        }

        /* Power of 1 just gives the base, or if the base is 1 */
        if (n == 1 || x == 1.0 || x == -1.0) {
            if (x < 0 && n % 2 == 0)
                return ((-1.0) * theBase);
            return (theBase);
        }

        negative = n < 0 ? true : false;
        if (n == Integer.MIN_VALUE) { 
            return(0.0);
        } else {
            expo = negative ? (-1 * n) : n;
        }


        System.out.println(expo);

        theResult = theBase;
        for (i = 1; i < expo; i++) {
            theResult = theResult * theBase;
        }

        if (negative) {
            theResult = 1.0 / theResult;
        }

        return (theResult.doubleValue());
    }
}
