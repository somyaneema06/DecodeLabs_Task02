import java .util.Scanner;

public class GradeCalculator {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total marks : ");
        int total_marks = sc.nextInt();

        System.out.println("Enter your marks in Mathematics");
        int m1 = sc.nextInt();
        System.out.println("Enter your marks in Physics");
        int m2 = sc.nextInt();
        System.out.println("Enter your marks in Chemistry");
        int m3 = sc.nextInt();
        System.out.println("Enter your marks in English");
        int m4 = sc.nextInt();
        System.out.println("Enter your marks in IT");
        int m5 = sc.nextInt();

        int avg_marks = (m1+m2+m3+m4+m5) / 5;
        System.out.println("Average marks is : " +avg_marks);

        int sum = (m1+m2+m3+m4+m5);

        float Percentage = ( (sum)*100.0f ) / total_marks;
        System.out.println("Percentage is : " + Percentage);


        if (Percentage >= 90 ){
            System.out.println("Grade : A");
        }
        else if(Percentage >= 80){
            System.out.println("Grade : B");
        }
        else if(Percentage >= 70){
            System.out.println("Grade : C");
        }
        else if (Percentage >= 60) {
            System.out.println("Grade : D");
        }
        else if(Percentage >= 50 ){
            System.out.println("Grade : E");
        }
        else if (Percentage >= 40){
            System.out.println("Grade : E");
        }
        else{
            System.out.println("Fail");
        }
    }
}

