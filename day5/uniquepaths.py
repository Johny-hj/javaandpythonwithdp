import math
def unip(m,n):
    return math.comb(m+n-2,m-1)
'''
def uniquepath(m,n):
    dp=[[1]*n for i in range(m)]
    for i in range(1,m):
        for j in range(1,n):
            dp[i][j]=dp[i-1][j]+dp[i][j-1]
    return dp[m-1][n-1]
'''
m=3
n=2
print(unip(m,n))