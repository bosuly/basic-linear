/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package linear.search;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class LinearSearch {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("How many student IDs? ");
        int n = sc.nextInt();

        int[] ids = new int[n];
        System.out.println("Enter " + n + " student IDs:");
        for (int i = 0; i < n; i++) {
            ids[i] = sc.nextInt();
        }

        
        System.out.print("Enter ID to search: ");
        int target = sc.nextInt();

        
        int pos = -1;
        for (int i = 0; i < n; i++) {
            if (ids[i] == target) {
                pos = i;
                break;
            }
        }

       
        if (pos == -1) {
            System.out.println("Not Found");
        } else {
            System.out.println("ID " + target + " found at position: " + (pos + 1));
        }

        sc.close();
    }
}
