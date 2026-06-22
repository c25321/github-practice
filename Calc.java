import java.io.*;
import java.util.Scanner;

public class Cale {
    public static int add(int a, int b){
        return a + b;
    }

<<<<<<< HEAD
    public static int sub(int a, int b){
        return a - b;
    }

=======
>>>>>>> main
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);

        int a = stdIn.nextInt();
        int b = stdIn.nextInt();

<<<<<<< HEAD
        System.out.println("add: " + add(a,b));
        System.out.println("sub: " + sub(a,b));
=======
        System.out.println("total: " + add(a,b));
>>>>>>> main
    }
}