/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package arithexception;

/**
 *
 * @author Contributor
 */
public class ArithException {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       try{ 
        int num = 0;
        double ans = 5/num;
       }
        catch (java.lang.ArithmeticException i){
        System.out.println("Error is " + i);
        System.out.println("Please enter a diffrent number.");
    }
        
        
        
        
    }
    
}
