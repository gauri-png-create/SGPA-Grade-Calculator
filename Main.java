
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Please enter the no. of subjects:");
        int n=sc.nextInt();
        Subject [] subject=new Subject[n];
        for(int i=0;i<n;i++){
            sc.nextLine();

            System.out.print("Enter the subjects:");
            String sub=sc.nextLine();

            System.out.print("Enter the marks:");
            double marks=sc.nextDouble();

            System.out.print("Enter the credits:");
            double credits=sc.nextDouble();

           // subject[i]=new Subject(String sub,double marks, double credits);
            subject[i] = new Subject(sub, marks, credits);
        }

       double totalpoints=0.0;
        double totalcredits=0.0;
        for(int i=0;i<n;i++){
            double gp=subject[i].getGradepoint();
            double cred=subject[i].credits;
            String  gd=subject[i].getLetterPoint();

            totalpoints=totalpoints+(gp*cred);
            totalcredits=totalcredits+cred;


            double SGPA= totalpoints / totalcredits;

            System.out.println("YOUR RESULT:");
            System.out.println("Total Credits:"+totalcredits);
            System.out.println("SGPA:"+SGPA);
            System.out.println(gd);

        }


    }
}