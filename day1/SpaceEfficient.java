package day1;
public class SpaceEfficient {
    static int fib(int n){
        int p2=0;
        int p1=1;
        for(int i=2;i<=n;i++){
            int curr=p2+p1;
            p2=p1;
            p1=curr;
        }
        return p1;
    }
public static void main(String[] args) {
    int ans=fib(5);
    System.out.println(ans);
}
}
