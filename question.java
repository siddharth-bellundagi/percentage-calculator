import java.util.*;
public class question {
    public static void main(String[] args) {
        float total = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total marks of subject:");
        int total_marks = sc.nextInt();
        System.out.println("Enter the marks of sub 1:");
        float s1 = sc.nextFloat();
        total = total + s1;
        System.out.println("Enter the marks of sub 2:"); 
        float s2 = sc.nextFloat();
        total = total + s2;
        System.out.println("Enter the marks of sub 3:");
        float s3 = sc.nextFloat();   
        total = total + s3;
        System.out.println("Enter the marks of sub 4:");    
        float s4 = sc.nextFloat();
        total = total + s4;
        System.out.println("Enter the marks of sub 5:");
        float s5 = sc.nextFloat();
        total = total + s5;
        float percentage = (total / (total_marks * 5)) * 100;
        System.out.println("The percentage is " + percentage + "%");
    }
}
