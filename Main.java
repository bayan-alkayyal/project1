package org.example;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] myArray = new char[3][3];
        myArray[0][0] = '1' ;
        myArray[0][1] = '2' ;
        myArray[0][2] = '3' ;

        myArray[1][0] = '4' ;
        myArray[1][1] = '5' ;
        myArray[1][2] = '6' ;

        myArray[2][0] = '7' ;
        myArray[2][1] = '8' ;
        myArray[2][2] = '9' ;


        boolean gameOver = false ;

        System.out.println("Welcome to the game");
        System.out.println("How many round you want to play (one ore three) ? ");
        int roundNum = input.nextInt();

        int playerScore = 0 ;
        int computerScore = 0 ;

        for(int r = 1 ; r <= roundNum ; r++) {
        System.out.println("Round " + r );

            resetBoard(myArray);
            showBoard(myArray);
        gameOver = false ;

            while (!gameOver) {
                boolean validMove = false;
                do {
                    System.out.println("Youre turn !");
                    int position = input.nextInt();

                    int[] pos = convertChoiceToArrayIndex(position);
                    int row = pos[0];
                    int col = pos[1];


                    if (checkingPosition(myArray, row, col)) {
                        myArray[row][col] = 'X';
                        validMove = true;
                        showBoard(myArray);

                        if (checkWin(myArray, 'X')) {
                            System.out.println("You win!");
                            playerScore++;
                            gameOver = true;
                            break;
                        }

                    } else {
                        System.out.println("This position has been taken, please choose another position");
                    }
                }//do

                while (!validMove);
                if (gameOver) break;

                boolean computerValidateMove = false;

                do {
                    int computerChoice = generateRandomNum();
                    int[] pos = convertChoiceToArrayIndex(computerChoice);
                    int row = pos[0];
                    int col = pos[1];

                    if (checkingPosition(myArray, row, col)) {
                        myArray[row][col] = 'O';
                        computerValidateMove = true;
                        System.out.println("Computer has chosen");
                        showBoard(myArray);

                        if (checkWin(myArray, 'O')) {
                            System.out.println("Computer wins!");
                            computerScore++;
                            gameOver = true;
                            break;
                        }

                    }
                }

                while (!computerValidateMove);
                if (gameOver) break;

            }

        }//round loop

        System.out.println("Final results:");
        System.out.println("Player score: " + playerScore);
        System.out.println("Computer score: " + computerScore);

        if (playerScore > computerScore) {
            System.out.println("You are the FINAL WINNER!");
        }
        else if (computerScore > playerScore) {
            System.out.println("Computer is the FINAL WINNER!");
        }
        else {
            System.out.println("It's a DRAW!");
        }



    }//main





    static void showBoard(char[][] array){
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                System.out.print(" " + array[row][col] + " ");

                if(col < 2){
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if(row < 2){
                System.out.println("----+-----+----");
            }
        }
    }

    static int[] convertChoiceToArrayIndex(int choice){
        int row = (choice - 1) / 3;
        int col = (choice - 1) % 3;
        int[] indexArray = {row , col};
        return indexArray;
    }

    static boolean checkingPosition(char[][] array, int row, int col) {
        return array[row][col] != 'X' && array[row][col] != 'O';
    }


    static int generateRandomNum(){
        Random randomNum = new Random();
        int min = 1 ;
        int max = 9 ;
        int rNum = randomNum.nextInt((max - min + 1))+min ;
        return rNum ;
    }

    static boolean checkWin(char[][] array , char player){
        for(int row = 0 ; row < array.length ; row++ ){
            if(array[row][0] == player && array[row][1] == player && array[row][2] == player){
                return true;
            }
        }//لوب تمر عالصفوف

        for(int col = 0 ; col < array.length ; col++){
            if(array[0][col] == player && array[1][col] == player && array[2][col] == player){
                return true ;
            }
        }//لوب تمر عالاعمده

        if(array[2][0] == player && array[1][1] == player && array[0][2] == player){
            return true;
        }

        if(array[0][0] == player && array[1][1] == player && array[2][2] == player){
            return true;
        }
        return false;
    }


    static void resetBoard(char[][] array){
        int counter = 1 ;
        for(int row = 0 ; row < array.length ; row++){
            for(int col = 0 ; col < array[row].length ; col++){
                array[row][col] = (char) (counter + '0');
                counter++;

        }
        }
    }








}