/**
 * @author: Rezvee Rahman
 * @date:   12/09/2026
 *
 * @details: Validate Sudoku board. I remember spending
 *           stupid amounts of time playing Sudoku. Reminds
 *           me of good times.
 *
 *           I did the solution in a very inefficient manner.
 *           Just do it for readability.
 *
 */ 
class Solution {
    /*
     * This could've been 2 variables because 
     * a sudoku board is a 9x9 grid (perfect square)
     * but for readability sakes.
     */
    private final byte MAX_ROW = 9;
    private final byte MAX_COL = 9;
    private final byte GR_ROW  = 3;
    private final byte GR_COL  = 3;

    public boolean isValidSudoku(char[][] board) {
        boolean isValid;
        int     rows;
        int     cols;

        isValid = true;
        /* Do the row group and column group check first. */
        for (rows = 0; rows < MAX_ROW; rows++) {
            isValid = validateRow(rows, board);
            if (isValid == false) {
                System.out.println("Falsified on the rows.");
                break;
            }

        }

        if (isValid) {
            for (cols = 0; cols < MAX_COL; cols++) {
                isValid = validateCol(cols, board);
                if (isValid == false) {
                    System.out.println("Falsified on the columns.");
                    break;
                }
            }
        }



        /* Do the 3x3 Group check next */
        if (isValid) {
            for (rows = 0; rows < GR_ROW; rows++) {
                for (cols = 0; cols < GR_COL; cols++) {
                    isValid = validateGroup(rows, cols, board);
                    if (!isValid)
                        break;
                }
                if (!isValid)
                    break;
            }

        }

        return (isValid);
    }

    /**
     * This method validates a row.
     * @param int rowPos (Row Position (0 - 8))
     * @param char[]][] the board
     * @return boolean valid
     */
    private boolean validateRow(int rowPos, char[][] board) {
        Character          ch;
        HashSet<Character> rowVals;
        boolean            valid;
        int                i;

        rowVals = new HashSet<Character>(9);
        valid = true;
        for (i = 0; i < MAX_ROW; i++) {
            ch = board[rowPos][i];
            if (ch != '.' && rowVals.contains(ch)) {
                valid = false;
                break;
            } else {
                rowVals.add(ch);
            }
        }

        return (valid);
    }

    /**
     * This method validates a column.
     * @param int colPos (Column Position (0 - 8))
     * @param char[]][] the board
     * @return boolean valid
     */
    private boolean validateCol(int colPos, char[][] board) {
        Character          ch;
        HashSet<Character> colVals;
        boolean            valid;
        int                i;

        colVals = new HashSet<Character>(9);
        valid = true;
        for (i = 0; i < MAX_COL; i++) {
            ch = board[i][colPos];
            if (ch != '.' && colVals.contains(ch)) {
                valid = false;
                break;
            } else {
                colVals.add(ch);
            }
        }

        return (valid);
    }

    /** 
     * This method validates a group.
     * @param int row
     * @param int col
     * @param char[]][] the board
     * @return boolean valid
     */
    private boolean validateGroup(int row, int col, char[][] board) {
        Character          ch;
        HashSet<Character> grChar;
        boolean            valid;
        int                r;
        int                c;
        int                rLim;
        int                cLim;

        /* board[row][col] */
        r    = (row * 3);
        rLim = (row * 3) + 3;
        c    = (col * 3);
        cLim = (col * 3) + 3;

        valid = true;
        grChar = new HashSet<Character>(9);

        for (; r < rLim; r++) {
            for (;c < cLim; c++) {
                /* System.out.println("R: " + r + " - " + "C: " + c); */
                ch = board[r][c];
                if (ch != '.' && grChar.contains(ch)) {
                    valid = false;
                    break;
                } else {
                    grChar.add(ch);
                }
            }
            c = col * 3; /* Reset the column */
            if (!valid) {
                break;
            }
        }

        return (valid);
    }
}
