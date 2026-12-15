class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> list = new ArrayList<>();
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(land[i][j] == 1) {
                    int k = i;
                    int l = j;
                    for(;k<n&&land[k][j]==1;k++) {
                        for(l=j;l<m&&land[k][l]==1;l++) {
                            land[k][l] = 0;
                        }
                    }
                    list.add(new int[]{i,j,k-1,l-1});
                }
            }
        }
        int [][]res = new int[list.size()][4];
        for(int i=0;i<list.size();i++) {
            for(int j=0;j<4;j++) {
                res[i][j] = list.get(i)[j];
            }
        }
        return res;
    }
}