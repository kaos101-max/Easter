// Daisuke Watanabe
// This program will calculate the date easter falls on given a year after 1583/2003.
public class Easter {
    public static void main(String[] args) {
        // code goes here
        int y = 2003;
        int a = y % 19;
        System.out.println("a= "+a);
        int b = y / 100;
        int c = y % 100;
        System.out.println("c= "+c);
        int d = b / 4;
        int e = b % 4;
        System.out.println("d= "+d);
        int f = b + 8 / 25;
        int g = b - f + 1 / 3;
        System.out.println("f= "+g);



    }
}
