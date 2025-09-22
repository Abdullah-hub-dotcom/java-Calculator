import java.util.Scanner;

class Calculator{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("------Java Console Calculator------");
            System.out.println("1-Addition");
            System.out.println("2-Subtraction");
            System.out.println("3-Multiplication");
            System.out.println("4-Division");
            System.out.println("5-Exit");
            System.out.println("Enter Your Choice:");
            choice= sc.nextInt();
            if(choice>=1 && choice<=4){
                System.out.println("Enter First Number");
                double a= sc.nextDouble();
                System.out.println("Enter Second Number");
                double b=sc.nextDouble();
                double result=0;
              switch (choice) {
                  case 1:
                      result = add(a, b);
                      break;
                  case 2:
                      result=sub(a,b);
                      break;
                  case 3:
                      result=multiply(a,b);
                      break;
                  case 4:
                      result=divide(a,b);
                      break;
              }
                System.out.println("Result="+result);
            }
            else if(choice==5){
                System.out.println("Exiting From Calculator");
                sc.close();
            }
            else {
                System.out.println("Invalid Choice");
            }
        }while (choice!=5);
        sc.close();
    }
    public static double add(double a,double b){
        return a+b;
    }
    public static double sub(double a,double b){
        return a-b;
    }
    public static double multiply(double a,double b){
        return a*b;
    }
    public static double divide(double a,double b){
        if(b==0){
            System.out.println("Error:Cant Divide By Zero");
        }
        return a/b;
    }
}