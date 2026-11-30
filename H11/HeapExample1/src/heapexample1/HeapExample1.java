/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package heapexample1;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
/**
 *
 * @author Jean Mehta
 */
public class HeapExample1 {

    /**
     * @param args the command line arguments
     */
    //so the thought was to do an array list but that changes too much to the
    //code so i opted to do 2 loops, one to count the other to add to the list
    public static void main(String[] args) {
        File input = new File("Radix.txt"); 
        Scanner scnr = null; 

        try {
            scnr = new Scanner(input); 
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            return;
        }
        
        //Integer[]data = {56,8,13,41,5,104,11,39,57,62,90,60};
        int count = 0;
        
        while (scnr.hasNextInt()){
            scnr.nextInt();
            count++;
        }
        scnr.close();
        
        Integer[]data = new Integer[count];
        
        //redeploy to refresh the file
        try {
            scnr = new Scanner(input); 
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            return;
        }
        
        for(int i = 0; i < count; i++){
            data[i] = scnr.nextInt();
        }
        
        if(count == 0){
            System.out.println("Empty");
            return;
        }
        
        Integer[] heap = CreateHeap(data);
        System.out.println("Sorted");
        for (int j=0; j<data.length; j++){
            System.out.print(heap[j]+ " ");
        }
        System.out.println();
        System.out.println();
        
        Integer[] sorted = deleteHeap(heap);
          System.out.println("after deleted");
        for (int i = 0; i < sorted.length; i++){
            System.out.print(sorted[i] + " ");
        }
        System.out.println();

       
    }
    
    
    public static Integer[] CreateHeap(Integer[]data){
        Integer[] heap = new Integer[data.length];
   
        heap[0]=data[0];
        
        for(int i=1; i<data.length; i++){ //insert data[n]
            heap[i]=data[i];
        //reheap if necessary
            int n=i;
            
            while(n > 0 && heap[(n-1)/2]<heap[n]){
                Integer temp=heap[(n-1)/2];
                heap[(n-1)/2]=heap[n];
                heap[n]=temp;
                n=(n-1)/2;
            }
        }
        return heap;
        
    }
    
    public static Integer[] deleteHeap(Integer[] heap){
        Integer[] sorted = new Integer[heap.length];
        
        int heapSize = heap.length;
        //max first, ascending
        for(int i = sorted.length - 1; i >= 0; i--){
            sorted[i] = heap[0]; //big = root
            
            heap[0] = heap[heapSize - 1]; //move last active item to root
            
            heap[heapSize - 1] = null; //clean just incase
            
            heapSize--; // smaller cuz he poofed one
            
            reheapDown(heap, heapSize);//fix heap order
        }
        
        return sorted;
    }
    
    //gotta reheap the stuff
    private static void reheapDown(Integer[] heap, int heapSize){
        //start root
        int parent = 0;
        
        //find leaf
        while(true){
            int left = 2 * parent + 1;
            
            if (left >= heapSize){
                break; // no kids
            }
            
            int right = left + 1;
            int big = left; //assume left is bigger
            
            if(right < heapSize && heap[right] > heap[left]){//cheack if right is there
                big = right;
            }
            
            //if bigger child beat parents, swap em
            if (heap[big] > heap[parent]){
                Integer temp = heap[parent];//the holder
                heap[parent] = heap[big];
                heap[big] = temp;
                
                parent = big; //now parent is bigger
            }
            else{//if parent are already bigger, leaves
                break;
            }
        }
    }
    
}
    

