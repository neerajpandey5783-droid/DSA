public class TowerofHanoi {
    public static void main(String[]args){
        hanoi(3,'A','B','C');


    }
    private static void hanoi(int n, char a, char b, char c){
        if(n==0)return;
        hanoi(n-1,a,b,c);
        System.out.println(a+"->"+c);
        hanoi(n-1,b,a,c);

    }
    
}
