package Recursion;

public class oneton {
    public static  void prin(int n){
        if (n == 0){
            System.out.println(n);
            return ;
        }
        prin(n-1); 
        System.out.println(n);
    }
    public static void main(String[] args) {
        prin(5);
    }
}
