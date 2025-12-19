import java.util.Scanner;
public class practicep {
public static void printp(int n)
{
  int dup=n;
  int rev=0;
  while (n>0)
   {
    int digit=(n%10);
    digit=digit*digit*digit;
    rev=(rev)+digit;
    n/=10;
  }
  if(rev == dup) 
  {
  System.out.println("True");
  }
  else{
    System.out.println("False");
  }
  
}
public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n");
    int n = sc.nextInt();
    printp(n);
  }
}