import java.util.Scanner;

public class TEST{


public static void main(String[] args){
Scanner ur_name=new Scanner(System.in);
System.out.print("entre ur name");

String name= ur_name.nextLine();
int age;
int i;
double note;
boolean student;
age=23;
note=19;
student=true;
if(student)
    {
        for(i=0;i<age;i++)
        System.out.println("the student"+ "" +"have "+ note +"and he just"+ age+" "+"and ur name is"+" "+ name);

}else{
    System.out.println("its note a student");
}

String prenom;
Scanner ur_nationality = new Scanner(System.in);
System.out.println("entre ur nationalite");
 prenom=ur_nationality.nextLine();
 System.err.println("yur nationali et " +" "+ prenom );

    
}
}