package com.pluralsight;

import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.Scanner;

public class SearchEngineLogger {
    public static void main(String[] args) {

        /*
        logs.txt - filewriter
        scanner
        datetime
        filereader, bufferedreader
        filewriter, bufferedwriter(.ture)

        write file: Launch -line 1
        while loop: isDone =false:
        String input = scanner
        prompt user enter search text.
        .write ( input)
        if input.ignorecase == x: isDone= ture, break;
         */
        Scanner input = new Scanner(System.in);
        LocalDateTime dateTimeNow = LocalDateTime.now();

        try{
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("logs.txt", true ));

            boolean isDone = false;
            while(!isDone){
                System.out.println("Enter a search term (x to exit");
                String searchTerm = input.nextLine();


                if(searchTerm.equalsIgnoreCase("x")){
                    isDone = true;

                }



            }





        }catch (Exception exception){
            System.err.println("Error logging search. " + exception);
        }







    }
}
