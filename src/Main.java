import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = 0;
        int num;

       /* for (x = 0; x < 5; x++) {

            System.out.println("Enter a number(for loop):");
            num= scanner.nextInt();
            System.out.println(num);
        }
        x=0;
        while(x<5){
            System.out.println("Enter a number(while loop):");
        num= scanner.nextInt();
        System.out.println(num);
        x++;}*/

        do {
            System.out.println("Enter a number(do loop):");
            num = scanner.nextInt();
            System.out.println(num);
            x++;
        }
            while(x<5);{
            System.out.println("Enter a number(while loop)");
            num = scanner.nextInt();
            System.out.println(num);
            x++;
        }
        }
    }
