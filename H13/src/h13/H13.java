/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package h13;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Zoobob5
 */
public class H13 {
    static String[] t = new String[121];//make the table 0 - 120
    static int good = 0;//is total probes used for all words
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        H13 ht = new H13();
        
        //snag file
        File f = new File("words_no_duplicates-1.txt");
        Scanner scnr;
        
        try{
            scnr = new Scanner(f);
        }
        catch (FileNotFoundException e){
            System.out.println("File Not Found");
            return;
        }
        
        //look and grab the words
        int count = 0;
        while(scnr.hasNext() && count < 100){
            String word = scnr.next();
            ht.add(word);
            count++;
        }
        
        //print
        System.out.println("The total number of probes in a successful search is " + good);
        System.out.println("The average number of probes in a successful search is " + (double) good / 100);
        System.out.println("The total number of probes in an unsuccessful search is " + ht.bad());
        System.out.println("The average number of probes in an unsuccessful search is " + (double) ht.bad() / 121);
        
    }
    
    
    //add 1 word using linear probs and traacking as we go
    public void add(String word){
        int i = hash(word);//start at hash index
        int acc = 1; //start at current word
        
        while(t[i] != null){//while occupied move to next pos and count
            i = (i + 1) % 121; //moving 1 spot at a time
            acc++;
        }
        
        t[i] = word;
        good += acc;//add to total
    }
    
    public static int hash(String word){//my h12 that i also took my time to make
        char first = word.charAt(0);
        char sec = word.charAt(1);
        
        int a1 = (int) first;
        int a2 = (int) sec;
        
        return (a1 + a2) % 121;
    }
    
    //
    public int bad(){//counting no good probes
        int tot = 0; //will hold all probe counts
        
        for(int i = 0; i < 121; i++){//loop thru all 121 possible postions
            int index = i;//separate so we dont change i
            int acc = 1;
            
            while (t[index]!= null){
                index = (index + 1) % 121;
                acc++;
            }
            tot += acc;
        }
        return tot; 
    }
    
}
