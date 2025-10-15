/**
 * Write the RUChange program inside the main method  according to the 
 * assignment description.
 * 
 * You should read the argument (number of cents due) as an int and then calculate 
 * the least number of coins needed to achieve that amount. Although your able to 
 * only use arithmetic operations to complete the assignment, you should use loops 
 * and conditionals as required by the assignment. You will also have to print out 
 * the number of quarters, dimes, nickles, and pennies needed to obtain that amount 
 * of change.
 * 
 * To compile:
 *        javac RUChange.java
 * To execute:
 *        java RUChange 76
 * 
 * DO NOT change the class name
 * DO NOT use System.exit()
 * DO NOT change add import statements
 * DO NOT add project statement
 * 
 * @param args args[0] is the amount in cents to make change for
 * @author Ved Patel
 * @author Anna Lu
 */


public class RUChange {
    public static void main( String [] args ){
       
        int c = Integer.parseInt(args[0]);
        int q = 0, d = 0, n = 0, p = 0;

        while(c >0){
            if(c >=25){
                c-=25;
                q++;
            }
            if(c >=10){
                c-=10;
                d++;
            }
            if(c >=5){
                c-=5;
                n++;
            }
            if(c >=1){
                c-=1;
                p++;
            }
            
        }
        System.out.println("Quarters:" + q);
        System.out.println("Dimes:" + d  );
        System.out.println("Nickels:" + n);
        System.out.println("Pennies:" + p);

    }
 }
