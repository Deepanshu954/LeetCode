class Solution {
    public List<Integer> spiralOrder(int[][] mat) {
        List<Integer> list = new ArrayList<>();

        int top = 0;
        int bottom = mat.length - 1;

        int left = 0;
        int right = mat[0].length - 1;

        while(top <= bottom && left <= right) {

            // left -> right
            for(int col = left; col <= right; col++) {
                list.add(mat[top][col]);
            }
            top++;

            // top -> bottom
            for(int row = top; row <= bottom; row++) {
                list.add(mat[row][right]);
            }
            right--;


            // right -> left
            if(top <= bottom) {

                for(int col = right; col >= left; col--) {
                    list.add(mat[bottom][col]);
                }
                bottom--;
            }

            // bottom -> top
            if(left <= right) {
                for(int row = bottom; row >= top; row--) {
                    list.add(mat[row][left]);
                }
                left++;
            }
        }

        return list;
    }
}