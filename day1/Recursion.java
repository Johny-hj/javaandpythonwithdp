package day1;

public class Recursion {
    static int factR(int n){
        if (n==0 || n==1){
            return 1;
        }
        return n * factR(n-1);
    }
    static  int fibR(int n){
        if(n==0)
            return 0;
        if(n==1)
            return 1;
        return  fibR(n-1)+fibR(n-2);
    }
    static int trib(int n){
        if(n==0)
            return 0;
        if(n==1 || n== 2)
            return 1;
        return trib(n-1)+trib(n-2)+trib(n-3);
    }
public static void main(String[] args){
    
    int a=factR(5);
    System.out.println(a);
    int b=fibR(5);
    System.out.println(b);
    int c=trib(5);
    System.out.println(c);
}
}
