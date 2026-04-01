package com.pack1;
import java.util.Scanner;
public class bubblesort {
    public static void main(String[]args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = obj.nextInt();
        boolean swapped;
        int i ,j, a[] = new int[size];
        System.out.println("Enter "+size+" element");
        for(i=0;i<a.length;i++){
            a[i]=obj.nextInt();
        }
        
        for(i=0;i<a.length-1; i++){
            swapped = false;
            for(j=0;j<a.length-i-1;j++){
                if(a[j]>a[j+1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                    swapped = true;

                }

            }
            if(!swapped)break;
        }
        System.out.println("Sorted Array:");
        for (int num : a) {
            System.out.print(num + " ");
        }
        obj.close();

    }
}
