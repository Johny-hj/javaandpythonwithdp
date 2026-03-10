def rob2(arr):  
    def rob_li(nums):
        p1=0
        p2=0
        for i in nums:
            t=max(p1,p2+i)
            p2=p1
            p1=t
        return p1
    if len(arr) == 1:
        return arr[0]
    return max(rob_li(arr[:1]),rob_li(arr[:-1]))
arr=[1,2,3,1]
print(rob2(arr))