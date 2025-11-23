import java.util.Scanner;

public class Main {

    public static void main(String[] args){

     Scanner scanner = new Scanner(System.in);


     int age;
     String name;

     System.out.print("enter your name:");
      name = scanner.nextLine();

     System.out.print("Enter  your age: ");
     age = scanner.nextInt();

     //group 1
    if(name.isEmpty()){

        System.out.print("you didnt enter your name ");

    }

    else{
        System.out.print("sup " + name + " !");
    }

    //group 2
     if(age>=65){
         System.out.println("you are an senior");
     }
     else if(age>=18){
             System.out.println("ur a adult");

     }
     else if(age<0){

         System.out.println("you havent been born yet");
     }

     else if(age == 0){
         System.out.println("you are a baby");
     }
     else{
         System.out.println("ur a child");
     }

     scanner.close();
    }
}
