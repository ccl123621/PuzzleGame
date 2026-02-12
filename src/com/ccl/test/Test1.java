package com.ccl.test;

public class Test1 {
    public static void main(String[] args) {
        int[] tempArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        //打乱数组
        for (int i = 0; i < tempArr.length; i++) {
            int rand = (int) (Math.random() * 16);
            int temp = tempArr[i];
            tempArr[i] = tempArr[rand];
            tempArr[rand] = temp;
        }
        int[][] data = new int[4][4];
        //四个一组赋值给二维数组。注：遍历思想很新
        for (int i = 0; i < tempArr.length; i++) {
            data[i / 4][i % 4] = tempArr[i];
        }
        //显示
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(data[i][j]+" ");
            }
            System.out.println();
        }
    }
}
