import java.util.Scanner;
public class helloWorld {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("=> Hello World!");
        System.out.println("=> What Is Your Name?");

        System.out.print("=>");
        String response = input.nextLine();

        System.out.println("=> " +response+ " Is A Very Good Name!");
        input.close();
    }
}