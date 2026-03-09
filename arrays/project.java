import java.util.Scanner;
public class project{
    public static void main(String[] args)
    {
      Scanner scanner=new Scanner(System.in);
      System.out.print("Enter Student name:");
      String name=scanner.nextLine();
      System.out.print("Enter Roll Number:");
      int roll=scanner.nextInt();
      System.out.print("Enter number of subjects:");
      int numSubjects=scanner.nextInt();
      int[] marks=new int[numSubjects];
      for(int i=0;i<numSubjects;i++) 
      {
        System.out.print("Enter marks for subject"+(i+1)+":");
        marks[i]=scanner.nextInt();
      }
      Student student=new Student(name,roll,marks);
      student.grade=GradeCalculator.calculateGrade(student.average);
      System.out.println("\n---Student Report---");
      System.out.println("Name:"+student.name);
      System.out.println("Roll Number:"+student.rollNumber);
      System.out.println("Total Marks:"+student.total);
      System.out.println("Average:"+student.average);
      System.out.println("Grade:"+student.grade);
      scanner.close();

    }
}
class Student{
  String name;
  int rollNumber;
  int[] marks;
  int total;
  double average;
  char grade;
  public Student(String name,int rollNumber,int[] marks){
    this.name=name;
    this.rollNumber=rollNumber;
    this.marks=marks;
    calculateTotalAndAverage();
  }
  private void calculateTotalAndAverage(){
    total=0;
    for(int mark:marks){
      total+=mark;
}
average=(double)total/marks.length;
  }
}
class GradeCalculator{
  public static char calculateGrade(double average){
    if(average>=90)return 'A';
    else if(average>=80)return'B';
    else if(average>=70)return'C';
else if(average>=60)return'D';
else return 'F';
  }
}