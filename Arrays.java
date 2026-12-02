import java.util.*;

//Pairs in an Array

public class Arrays {
    public static void printPairs(int numbers[]) {
        int tp = 0;

        for(int i=0; i<numbers.length; i++) {
            int curr = numbers[i]; // 2, 4, 6, 8, 10
            for(int j=i+1; j<numbers.length; j++) {
                System.out.print("(" + curr + "," + numbers[j] + ")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("total pairs = " + tp);
    }

    // Linear search

    public static int linearSearch(int numbers[], int key) {
        for(int i=0; i<numbers.length; i++) {
            if(numbers[i] == key) {
                return i;
            }
        }
        return -1;
    }

 
    public static void main(String args[]){
        int numbers[] = {2, 4, 6, 8, 10};
        //  printPairs(numbers);
        int key = 6;
        int index = linearSearch(numbers, key);
        if(index == -1) {
            System.out.println("Key not found");
        } else {
            System.out.println("Key found at index: " + index);
        }
    }
 }
    