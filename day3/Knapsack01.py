def knapsack01(val,we,c):
    n=len(val)
    dp = [[0]*(c+1) for _ in range(n+1)]
    for i in range(1,n+1):
        for j in range(1,c+1):
            if (we[i-1]<=j):
                dp[i][j]=max(dp[i-1][j],val[i-1]+dp[i-1][j-we[i-1]])
            else:
                dp[i][j]=dp[i-1][j]
    return dp[n][c]
val=[1,10,6]
we=[3,1,2]
c=3
print(knapsack01(val,we,c))