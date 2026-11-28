/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.LinkedList;

/**
 *
 * @author Zoobob5
 */
public class L8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        File input = new File("lab8.txt"); // File input
        Scanner scnr = null; // Used for reading file

        try {
            scnr = new Scanner(input); // Open the file
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
           
        }
        
        int n = scnr.nextInt();
        int[][] tree = new int[n][3];
        fill(tree);
        
        tree[0][0] = scnr.nextInt();
        for (int i = 1; i < n; i++){
            int cur = 0;
            int val = scnr.nextInt();
            
            tree[i][0] = val;
            
            while (true){
                if(val < tree[cur][0]){
                    if(tree[cur][1] == -1){
                        tree[cur][1] = i;
                        break;
                    }
                    cur = tree[cur][1];
                }
                else{
                    if(tree[cur][2] == -1){
                        tree[cur][2] = i;
                        break;
                    }
                    cur = tree[cur][2];
                }
            } 
        }
        
        System.out.println("I V  L R");
        
        for (int i = 0; i < n; i++){
      
                System.out.println(i + " " + tree[i][0] + " " + tree[i][1] + " "+ tree[i][2]);
            }
        
        

    }
    
    public static int[][] fill(int[][] l){
        for (int i = 0; i < l.length; i++){
            l[i][1] = -1;
            l[i][2] = -1;
        }
        return l;
    }
    
}
