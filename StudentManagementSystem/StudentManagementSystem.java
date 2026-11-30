package StudentManagementSystem;
import java.util.*;
import java.io.*;
class StudentManager{
    private ArrayList<Student>students=new ArrayList<>();
    private final String FILE_NAME="students.txt";
    public StudentManager(){
        loadStudents();
    }
}
public class StudentManagementSystem {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StudentManager manager=new StudentManager();
        while(true){
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. List All Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice;
            try{
                choice=Integer.parseInt(sc.nextLine());

            }
            catch(NumberFormatException e){
                System.out.println("Please enter a valid number!");
                continue;

            }
            switch(choice){
                case 1:
                    System.out.print("Enter name: ");
                    String name=sc.nextLine().trim();
                    if(name.isEmpty()||name.contains(",")){
                        System.out.println("Invalid name");
                        break;
                    }
                    System.out.print("Enter roll num: ");
                    int roll;
                    try{
                        roll=Integer.parseInt(sc.nextLine());
                        if(roll<=0){
                            System.out.println("Roll is invalid");
                            break;
                        }
                    }
                    catch(NumberFormatException e){
                        System.out.println("Invalid roll number!");
                        break;
                    }
                    System.out.print("Enter grade: ");
                    String grade = sc.nextLine().trim();
                    if (grade.isEmpty() || grade.contains(",")) {
                        System.out.println("Invalid grade!");
                        break;
                    }
                    Student student=new Student(name,roll,grade);
                    manager.addStudent(student);
                    break;
            }
        }
    }
}
