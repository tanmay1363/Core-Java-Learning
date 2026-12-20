package day02;
import java.util.Scanner;
public class PracticeSet1 {
    public static void main(String[] args){

        Scanner m = new Scanner(System.in);

        System.out.println("enter the marks in subject 1");
        float m1 = m.nextFloat();;
        System.out.println("enter the marks in subject 2");
        float m2 = m.nextFloat();
        System.out.println("enter the marks in subject 3");
        float m3 = m.nextFloat();
        System.out.println("enter the marks in subject 4");
        float m4 = m.nextFloat();
        System.out.println("enter the marks in subject 5");
        float m5 = m.nextFloat();

        float p = (m1+m2+m3+m4+m5)/500;
        float per = p*100;

        System.out.println("The calculated percentage is : "+ per);
    }
}
