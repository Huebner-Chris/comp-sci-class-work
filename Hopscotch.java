public class Hopscotch {
    /*************************************************************************
 *  Compilation:  javac Hopscotch.java
 *  Execution:    java Hopscotch size
 *
 *  @author Ram Buditi
 *
    *************************************************************************/
    
    /* Prints all rectangles on the hopscotch path with first 
       the center rectangles, then the left rectangles,
       and lastly the right rectangles as a sequence of
       integers.

       size: The size of the hopscotch path(the total number of rectangles)
     */
    public static void main(String[] args) {
     int n = Integer.parseInt(args[0]);

      
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 1) {
                System.out.print(i + " ");
            }
        }

    
        for (int k = 1; k <= n; k++) {
            if (k % 3 == 2) {
                System.out.print(k + " ");
            }
        }

        
        for (int j = 1; j <= n; j++) {
            if (j % 3 == 0) {
                System.out.print(j + " ");
            }
        }

        System.out.println();
    }
}

    

