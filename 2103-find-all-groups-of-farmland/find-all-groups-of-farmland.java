class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        boolean[][] vis = new boolean[n][m];
        List<int []> list = new ArrayList<>();


        for(int i = 0 ; i < n ; i++)
        {
            for(int j = 0 ; j < m ; j++)
            {
                if(!vis[i][j] && land[i][j] == 1)
                {
                    int[] pos = {i,j,i,j};
                    dfs(i,j,pos,vis,land);

                    list.add(pos);
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }

    public void dfs(int i , int j , int[] pos, boolean[][] vis, int[][] land)
    {
        vis[i][j] = true;

        int[] di = {-1,0,1,0};
        int[] dj = {0,1,0,-1};

        for(int ind = 0 ; ind < 4 ; ind++)
        {
            int ni = i+di[ind];
            int nj = j+dj[ind];

            if(ni >= 0 && ni < land.length && nj >= 0 && nj < land[0].length && land[ni][nj] == 1 && !vis[ni][nj])
            {
                if(pos[0] > ni)
                {
                    pos[0] = ni;
                }
                if(pos[1] > nj)
                {
                    pos[1] = nj;
                }
                if(pos[2] < ni)
                {
                    pos[2] = ni;
                }
               if(pos[3] < nj)
                {
                    pos[3] = nj;
                }
                dfs(ni,nj,pos,vis,land);
            }
        }
    }
}