import java.util.Scanner;

class main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
     
     System.out.println("Enter a three number:");
     int a=sc.nextInt();
     int b=sc.nextInt();
     int c=sc.nextInt();
     if(a>b&&a>c){
        System.out.println("Largest number=" +a);
    
     }
     else if(b>c){
        System.out.println("Largest number=" +b);
     }
     else{
        System.out.println("Largest number=" +c);

     }
    }
}