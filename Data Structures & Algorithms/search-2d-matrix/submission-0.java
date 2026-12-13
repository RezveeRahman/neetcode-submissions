/**
 * @author: Rezvee Rahman
 * @date:   12/13/2026
 *
 * @details: finding if the target exists in a matrix.
 */

class Solution {
    
    private int maxMatrixRow;
    private int maxMatrixCol;

    public boolean searchMatrix(int[][] matrix, int target) {
        boolean targetFound;
        int     rowIndex;
        int     colIndex;
    
        maxMatrixRow = matrix.length;
        maxMatrixCol = matrix[0].length;

        rowIndex = narrowDownRow(matrix, target);
        colIndex = narrowDownCol(matrix, target);
        if (rowIndex == -1 || colIndex == -1)
            return (false);

        targetFound = foundValue(matrix, rowIndex, colIndex, target);

        return (targetFound);

    }

    private boolean foundValue(int[][] matrix, int row, int col, int target) {
        boolean targetFound;
        int     i;
        int     j;
        

        i = 0;
        j = 0;
        targetFound = false;

        /* Traverse down the Row to find target. */
        if (!targetFound) {
            for (;i < maxMatrixCol; i++) {
                if (matrix[row][i] == target) {
                    targetFound = true;
                    break;
                }
            }
        }

        /* Traverse down the Col to find the target. */
        if (!targetFound) {
            for (;j < maxMatrixRow; j++) {
                if (matrix[j][col] == target) {
                    targetFound = true;
                    break;
                }
            }
        }

        return (targetFound);
    }

    /**
     * This method will find the index for the row the target might live.
     * However, we have to see if the column index is valid to confirm.
     * @param int[][] matrix
     * @param int     target
     * @return int (-1 if not found)
     */
    private int narrowDownRow(int[][] matrix, int target) {
        boolean rangeFound;
        int     i;

        i = 0;
        rangeFound = false;
        for (;i < maxMatrixRow; i++) {
            if (target >= matrix[i][0] && target <= matrix[i][maxMatrixCol - 1]) {
                System.out.println("R0: " + matrix[i][0]);
                System.out.println("R1: " + matrix[i][maxMatrixCol - 1]);
                rangeFound = true;
                break;
            }
        }

        return (rangeFound ? i : -1);
    }

    /**
     * This method will find the index for the column the target might live.
     * However, we have to see if the row index is valid to confirm.
     * @param int[][] matrix
     * @param int     target
     * @return int (-1 if not found)
     */
    private int narrowDownCol(int[][] matrix, int target) {
        boolean rangeFound;
        int     i;

        i = 0;
        rangeFound = false;
        for (;i < maxMatrixCol; i++) {
            if (target >= matrix[0][i] && target <= matrix[maxMatrixRow - 1][i]) {
                System.out.println("C0: " + matrix[0][i]);
                System.out.println("C1: " + matrix[maxMatrixRow - 1][i]);
                rangeFound = true;
                break;
            }
        }

        return (rangeFound ? i : -1);
    }
}
