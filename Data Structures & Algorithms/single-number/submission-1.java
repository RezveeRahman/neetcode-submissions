/* This is a my brute force method of doing this */
class Solution {
    public int singleNumber(int[] nums) {
        HashSet<Integer>  hs;
        HashSet<Integer>  dupes;
        Iterator<Integer> iter;
        int               sol;

        hs = new HashSet<Integer>(nums.length);
        dupes = new HashSet<Integer>(nums.length);
        for (int i : nums) {
            if (hs.add(i)) {
            } else {
                dupes.add(i);
            }
        }

        for (Integer i : dupes) {
            if (hs.contains(i)) {
                hs.remove(i);
            }
        }
        
        iter = hs.iterator();
        sol = iter.next();        

        return (sol);
    }
}
