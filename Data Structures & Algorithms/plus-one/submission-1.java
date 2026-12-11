/**
 * @author: Rezvee Rahman
 * @date:   12/11/2026
 *
 * @detail: Hack job maybe?
 *
 */

class Solution {
    public int[] plusOne(int[] digits) {
        StringBuilder digitChar;
        Long          objDigits;
        char[]        toFinal;
        int[]         theResult;
        int           i;

        digitChar = new StringBuilder();
        for (int k : digits)
            digitChar.append(k);

        objDigits = new Long(digitChar.toString());
        digitChar.delete(0, digits.length);
        objDigits = Long.sum(objDigits.longValue(), 1);
        toFinal = objDigits.toString().toCharArray();
        theResult = new int[toFinal.length];

        for (i = 0; i < toFinal.length; i++) {
            theResult[i] = Integer.parseInt(Character.toString(toFinal[i]));
        }
            

        return (theResult);
    }
}
