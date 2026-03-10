def fact(k):
    if (k==0 or k==1):
        return 1
    return k * fact(k-1)
k=5
print(fact(k))
def fib(n):
    if n==0:
        return 0
    if n==1:
        return 1
    return fib(n-1) + fib(n-2)
n=6
print(fib(n))
def trib(x):
    if x==0:
        return 0
    if (x==1 or x== 2):
        return 1
    return trib(x-1)+trib(x-2)+trib(x-3)
x=10
print(trib(x))