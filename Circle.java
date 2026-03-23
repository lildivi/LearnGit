// import java.util.Scanner;
// public class Circle{
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number:");
//             int r=sc.nextInt();
//         double area=3.14*r*r;
//         System.out.println(area);
            
            
//         }
//     }




// import java.util.Scanner;
// public class Circle{
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number:");
//         double n=sc.nextDouble();
//         double fahrenheit=(n*9/5)+32;
//         System.out.println("fahrenheit:" + fahrenheit);
//     }
// }



// import java.util.Scanner;
// public class Circle{
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number:");
//         int year=sc.nextInt();
//         if(year%400==0 || year%4==0 && year%100!=0){
//             System.out.println("year is leap");
//             }
//         else{
//             System.out.println("not leap year");
//         }
//     }
// }


// import java.util.Scanner;
// public class Circle{
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number:");
//         int n=sc.nextInt();
//         int ans=0;
//         for(int i=1;i<n;i++){
//              ans=ans+i;
            
//         }
//             System.out.println(ans);
//         }
                   
//     }


//     import java.util.Scanner;
// public class Circle{
//     public static void main(String a[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter a number:");
//         int n=sc.nextInt();
//         String s=Integer.toString(n);
//         int ans=s.length();
//         System.out.println(ans);
//     }
// }



import java.util.Scanner;
public class Circle{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int ans=0;
        while(n!=0){ //here n!=0
            int digit=n%10;//here last digit
            ans=ans+digit;//digit ni ans ki add 
            n=n/10;//last digit remove
            
            }
            System.out.println(ans);
    }
}