/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package h12;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 *
 * @author Zoobob5
 */
public class H12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        File f = new File("words.txt");
        Scanner scnr;
        
        try{
            scnr = new Scanner(f);
        }
        catch (FileNotFoundException e){
            System.out.println("File Not Found");
            return;
        }
        
        int loop = 0;
        
        while(scnr.hasNext() && loop < 100){
            String word = scnr.next();
        
            int hashVal = hash(word);
        
            System.out.println(loop + " " + word + " " + hashVal);
        
            loop++;
        }
    }
    
    public static int hash(String word){
        char first = word.charAt(0);
        char sec = word.charAt(1);
        
        int a1 = (int) first;
        int a2 = (int) sec;
        
        return (a1 + a2) % 121;
    }
    
}
