/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package h14;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Zoobob5
 */
public class H14 {

    /**
     * @param args the command line arguments
     */
    
    static Node[] t = new Node[121];//make the table 0 - 120
    
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //the idea is pretty much the same as h13 but now with nodes
        H14 ht = new H14(); //it was am interesting way to do things
        //wanted to match the node style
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
        while(scnr.hasNext() && count < 4000){
            ht.add(scnr.next());
            count++;
        }
        
        int bom = ht.good();//bom means good in portuguese
        int naobom = ht.bad();//nao means no
        //print
        System.out.println("The total number of probes in a successful search is " + bom);
        System.out.println("The average number of probes in a successful search is " + (double) bom / 4000);
        System.out.println("The total number of probes in an unsuccessful search is " + naobom);
        System.out.println("The average number of probes in an unsuccessful search is " + (double) naobom / 121);
        
    }
    
    //From H13 but changed for Nodes
    //add 1 word using linear probs and traacking as we go
    public void add(String word){
        int i = hash(word);//start at hash index
        t[i] = new Node(word, t[i]);
    }
    
    public static int hash(String word){//my h12 that i also took my time to make
        char first = word.charAt(0);
        char sec = word.charAt(1);
        
        int a1 = (int) first;
        int a2 = (int) sec;
        
        return (a1 + a2) % 121;
    }
    
    //new
    //total probing to find all words in the table
    public int good(){
        int tot = 0;// total of all words
        
        for( int i = 0; i < 121; i++){
            int acc = 1;
            Node cur = t[i];
            
            while(cur != null){//while not empty
                tot += acc; //costs accesses to find
                acc++;
                cur = cur.next;
            }
        }
        return tot;
    }
    
    //same as h13 but fixed to handle nodes
    public int bad(){//counting no good probes
        int tot = 0; //will hold all probe counts
        
        for(int i = 0; i < 121; i++){//loop thru all 121 possible postions
            if (t[i] == null){
                tot++;
            }
            
            else{
                int size = 0;
                Node cur  = t[i];
                
                while(cur != null){//counting nodes
                    size++;
                    cur = cur.next;
                }
                tot += size;//not empty  = size
            }
        }
        return tot; 
    }
    
    
}
    

