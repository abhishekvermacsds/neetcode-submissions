class Solution {
    public void rotate(int[][] matrix) {
        int N = matrix.length;
       
        //step-1 trnaspose of the matrix
        // es baar hm bus value  ko (i,j) ki value ko(j,i) ki value   main daal dao matrix nahi chiye na hi bn asakte hain kyuki-> inplace athod ka use kar rh hain hm
        //step-2 reverse of the row of the matrix 

        for (int i=0; i<N; i++){
            for(int j=i+1; j<N; j++){
                //swap martric[i][j]=matrics[j][i];
                int temp = matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;

            }
        }
        //reverse all the rows of matrix 


        for(int row=0; row<N; row++){

            // new row for aa gy ab reverse start karo
            int startCol=0;
            int endCol=N-1;
            while(startCol<=endCol){
                int temp=matrix[row][startCol];
                matrix[row][startCol]=matrix[row][endCol];
                matrix[row][endCol]=temp;
                startCol++;
                endCol--;

            }
        }




        
        
    }
}
