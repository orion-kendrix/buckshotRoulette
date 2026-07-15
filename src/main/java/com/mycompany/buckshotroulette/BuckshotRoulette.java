/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.buckshotroulette;

/**
 *
 * @author BUDDY
 */
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class BuckshotRoulette {

    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to the game!\n1 Play\n2 Options\n3 Exit");
        int choice = Integer.parseInt(scan.nextLine());
        int start = 0;
        int attempt = 0;
        int shellsBlueDealer, shellsRedDealer, totalShellsDealer;
        int shellsUser = 0;
        switch (choice) {
            case 1 ->
                start = 1;
            case 2 ->
                start = 2;
            case 3 ->
                start = 3;
        }

        if (start == 1) {
            //Type the code of difficulty settings here...
            System.out.println("Choose your difficulty: ");
            int diffi = Integer.parseInt(scan.nextLine());
            switch (diffi) {
                case 1 ->
                    
            }
            
            
            
            System.out.println("Please sign the waiver");
            String name = scan.nextLine();
            System.out.println("Hello " + name + ", let's begin the game!");
            do {
                System.out.println("I enter the shells in an unkown order");
                totalShellsDealer = ThreadLocalRandom.current().nextInt(1, 7);
                shellsBlueDealer = ThreadLocalRandom.current().nextInt(1, totalShellsDealer);
                shellsRedDealer = ThreadLocalRandom.current().nextInt(1, totalShellsDealer - shellsBlueDealer);
                shellsUser = ThreadLocalRandom.current().nextInt(1, totalShellsDealer);
                System.out.println("Enter your choice");
                
                String shoot = scan.nextLine();
                if (shoot.equals("me")) {
                    if (shellsUser == shellsBlueDealer) {
                        System.out.println("safe");
                    } 
                    else if (shellsUser == shellsRedDealer) {
                        System.out.println("lose");
                    } 
                else if (shoot.equals("dealer")) {
                      
                    }
                }
                while (attempt > 0);
            }
            else if (start == 2) {
            System.out.println("Options:- ");
            //Type code for options here, it could either be a language selector or an about section..
        }
        else if (start == 3) {
            //Type exit code here...
        }

        }

    }
