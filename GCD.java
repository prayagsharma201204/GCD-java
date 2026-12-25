import java.util.Scanner;
public class Assignment7{
    public static void main(String args[]){
        Assignment7 a7 = new Assignment7();
        Scanner x = new Scanner(System.in);
        System.out.println("Choose One Option -- \n1. GCD Calculator\n2.Sum & Count of Even & Odd Number\n");
        int n = x.nextInt();
        if(n==1)
            a7.GCD();
        else if(n==2)
            a7.SumEvenOdd();
        else
            System.out.println("You Have Entered Wrong Input -- ");
            
    }
    void GCD(){
        System.out.println("\nGCD Calculator -- ");
        int n1 , n2 , min  , gcd = 1;
        Scanner x = new Scanner(System.in);
        System.out.print("Enter a First Number -- ");
        n1 = x.nextInt();
        System.out.print("Enter a Second Number -- ");
        n2 = x.nextInt();
        min=(n1 < n2)?n1 : n2;
        for(int i = 1 ; i <= min ; i++){
            gcd = (n1 % i == 0 && n2 % i ==0)? i : gcd;
        }
        System.out.println("GCD of " + n1 + " and " + n2 + " is " + gcd + "\n\n");
    }
    void SumEvenOdd(){
        System.out.println("Sum & Count of Even & Odd Number -- ");
        int n , so=0 , se=0 , co=0 , ce=0 ;
        Scanner x = new Scanner(System.in);
        System.out.print("Enter a Number -- ");
        n = x.nextInt();
        for(int t = n ; n > 0 ; n=n/10){
            if((n % 10 ) % 2 == 0){
                se = se + n%10;
                ce++;
            }else{
                so = so + n%10;
                co++;
            }
        }
        System.out.println("Sum of All Even Number -- " + se);
        System.out.println("Count of  Even Number -- " + ce);
        System.out.println("Sum of All Odd Number -- " + so);
        System.out.println("Sum of Odd Number -- " + co);
    }

}