import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double weight ;
        double newweight;
        int choice ;
        System.out.println("weight conversion programme ");
        System.out.println("1:convert lbs to kgs");
        System.out.println("2:convert kgs to lbs");

        System.out.println("choose an options:");
        choice =input.nextInt();
        if (choice ==1){
            System.out.println("Enter weight in lbs:");
            weight =input.nextDouble();
            newweight = weight*0.453592;
            System.out.println("new weight is :"+newweight);
        }
        else if (choice==2){
            System.out.println("enter the weight in kgs:");
            weight=input.nextDouble();
            newweight=weight*2.20462;
            System.out.println("new weight is :"+newweight);
        }
        else{
            System.out.println("invalid choice");
            System.out.println("choose an options");
        }



input.close();



    }
}