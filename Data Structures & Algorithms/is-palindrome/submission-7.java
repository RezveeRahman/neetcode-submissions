/**
 * @author: Rezvee Rahman
 * @date:   12/05/2026
 *
 * @Version: 21
 *
 * @description: My stupid attempt at a palindrome.
 *
 */

class Solution {
    public boolean isPalindrome(String s) {
        int     top_ptr;
        int     bot_ptr;
        boolean is_palindrome;
        String  ls;            /* Lowercase String */

        /* A cursed combination of regex */
        ls = s.replaceAll("[\\?\\.!\s,\'\":;]", "").trim().toLowerCase();
        is_palindrome = false;
        if (ls.length() <= 1)
            return true; /* I'm not joking, this is a test case... */
        else if (ls.length() == 2)
            /* Lazy ternary operator */
            return (ls.charAt(0) == ls.charAt(1)) ? true : false;


        top_ptr = ls.length() - 1;
        bot_ptr = 0;

        if ((ls.length() % 2) == 0) {
            while (top_ptr != bot_ptr) {
                if (ls.charAt(bot_ptr) == ls.charAt(top_ptr)) {
                    bot_ptr += 1;
                    top_ptr -= 1;
                } else {
                    break;
                }
                if ((bot_ptr - top_ptr) == 1)  {
                    is_palindrome = true;
                    break;
                }
            }
        } else {
            /* Obvious copy pasta - I got lazy */
            while (top_ptr != bot_ptr) {
                if (ls.charAt(bot_ptr) == ls.charAt(top_ptr)) {
                    bot_ptr += 1;
                    top_ptr -= 1;
                } else {
                    break;
                }
                if (bot_ptr == top_ptr) {
                    is_palindrome = true;
                    break;
                }
            }
        }

        return (is_palindrome);
    }
}
