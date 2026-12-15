class Solution {
    public int largestRectangleArea(int[] heights) {
        int[]            ht;
        int              newLarge;
        int              candidate;
        TreeSet<Integer> values;

        /* If the heights list is nothing */
        if (heights.length == 0) {
            return (0);
        } else if (heights.length == 1) {
            return (heights[0]);
        }

        values = new TreeSet<Integer>();
        for (int i : heights) {
            values.add(i);
        }

        ht = heights;
        candidate = 0;
        while (!values.isEmpty()) {
            ht = shaveOff(ht, values.last());
            values.remove(values.last());
            newLarge = findLargestAlgo(ht);
            if (candidate < newLarge) {
                candidate = newLarge;
            }
        }


        ht = heights;

        return (candidate);
    }



    /**
     * Shave off the heights to find a new candidate output.
     * Only shave off to the second highest value (e.g. 1 , 2, 7: shave off 2).
     * This algorithm only works with two or more values.
     */
    private int[] shaveOff(int[] h, int shaveOffVal) {;
        int i;

        for (i = 0; i < h.length; i++) {
            if (h[i] > shaveOffVal) {
                h[i] = shaveOffVal;
            }
        }

        return (h);
    }


    private int findLargestAlgo(int[] heights) {
        Stack<Integer> st;
        int            output;
        int            previous;
        int            largest;
        int            counter;
        int            bonus;

        st = new Stack<Integer>();

        for (int i : heights) {
            st.add(i);
        }

        largest = 0;
        counter = 0;
        bonus = 0;
        previous = 0;
        while(!st.empty()) {
            output = st.pop();
            if (counter >= 1) {
                if (output == previous) {
                    if (bonus == 0) {
                        bonus = previous + output; 
                    } else {
                        bonus += output;
                    }
                } else {
                    bonus = 0;
                }
            }

            if (output > largest) {
                largest = output;
            }

            if (bonus > largest) {
                largest = bonus;
            }

            previous = output;
            counter++;
        }

        System.out.println("Largest found was: " + largest);

        return (largest);
    }
}
