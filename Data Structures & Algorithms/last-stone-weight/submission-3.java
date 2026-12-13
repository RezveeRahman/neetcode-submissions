class Solution {
    public int lastStoneWeight(int[] stones) {
        ArrayList<Integer> stonesArr;
        int                i;
        int                st1;
        int                st2;
        int                st3;

        stonesArr = new ArrayList<Integer>(stones.length);
        for (int s : stones) {
            stonesArr.add(s);
        }

        i = 0;
        while(stonesArr.size() >= 2) {
            Collections.sort(stonesArr, Collections.reverseOrder());
            st1 = stonesArr.get(0);
            st2 = stonesArr.get(1);

            if (st1 > st2) {
                st3 = st1 - st2;
                stonesArr.set(0, st3);
                stonesArr.remove(1);         
            } else if (st1 < st2) {
                st3 = st2 - st1;
                stonesArr.set(0, st3);
                stonesArr.remove(1);
            } else {
                stonesArr.remove(0);
                stonesArr.remove(0);
            }
            stonesArr.trimToSize();
        }

        if (stonesArr.size() == 0) {
            return (0);
        } else {
            return (stonesArr.get(0));
        }

    }
}
