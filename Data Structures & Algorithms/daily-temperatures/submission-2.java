/**
 * @author: Rezvee Rahman
 * @date:   12/06/2026
 *
 * @detail: This program contains the solution for daily temperatrue
 *          I can't import the Java Stack class, so I created a boot
 *          leg version of it.
 */
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] diffList;
        Stack tempStack;
        int   i;
        int   num;

        diffList = new int[temperatures.length];
        tempStack = new Stack();

        tempStack = new Stack(temperatures);

        for (i = 0; i < temperatures.length; i++) {
            diffList[i] = tempStack.traverse();
            // System.out.println(tempStack.len());
            tempStack.pop();
        }

        return (diffList);
    }

    /* Some neet code BS where I can't import java Stack */
    private class Stack {

        private ArrayList<Integer> stack;

        public Stack() {
            stack = new ArrayList<>();
        }

        public Stack(int[] values) {
            stack = new ArrayList<>(values.length);
            for (int i : values)
                stack.add(i);
        }

        public void push(Integer o) {
            stack.add(o);
        }

        public Object pop() {
            return (stack.remove((int)0));
        }

        /* non stack function that is used for custom purposes */
        public int traverse() {
            boolean found;
            int     index;
            int     stackSize;

            found = false;
            stackSize = stack.size();
            for (index = 1; index < stackSize; index++) {
                if (stack.get(0) >= stack.get(index)) {
                } else if (stack.get(0) < stack.get(index)) {
                    found = true;
                    break;
                }
            }

            return (found ? index : 0);
        }

        public int len() {
            return (stack.size());
        }
    }
}
