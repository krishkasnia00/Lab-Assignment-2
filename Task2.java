import java.util.Scanner;
public class Task2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number of students:");
        int n=sc.nextInt();
        sc.nextLine();
        Student[] Students=new Student[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter details of Studnets:"+(i+1));
            Student s=new Student();
            System.out.print("Roll NO:");
            s.setRollNumber(sc.nextInt());
            sc.nextLine();
            System.out.print("Name:");
            s.setName(sc.nextLine());
            System.out.print("Course:");
            s.setCourse(sc.nextLine());
            System.out.print("Marks:");
            s.setMarks(sc.nextDouble());
            sc.nextLine();
            Students[i]=s;
            System.out.println("Student added succesfully\n");


        }   

        }
    }

