

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        List<Integer> result = new ArrayList<>();

        int startrow = 0;
        int startCol = 0;
        int endrow = m - 1;
        int endCol = n - 1;

        while (startrow <= endrow && startCol <= endCol) {

            // 1. Left to Right
            for (int col = startCol; col <= endCol; col++) {
                result.add(matrix[startrow][col]);
            }
            startrow++;

            // 2. Top to Bottom
            for (int row = startrow; row <= endrow; row++) {
                result.add(matrix[row][endCol]);
            }
            endCol--;

            // 3. Right to Left
            if (startrow <= endrow) {
                for (int col = endCol; col >= startCol; col--) {
                    result.add(matrix[endrow][col]);
                }
                endrow--;
            }

            // 4. Bottom to Top
            if (startCol <= endCol) {
                for (int row = endrow; row >= startrow; row--) {
                    result.add(matrix[row][startCol]);
                }
                startCol++;
            }
        }

        return result;
    }
}