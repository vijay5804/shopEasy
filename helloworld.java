import java.util.Scanner;
class helloworld {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        int age = scan.nextInt();
        scan.nextLine();
        String Address =scan.nextLine();
        System.out.println("My name is "+name);
        System.out.println("My age is"+age);
        System.out.println("My Address is"+Address);
    }
}   