package org.example;

import java.util.Scanner;


public class Main {

    static char[][] seats = new char[5][6];
    static Scanner inputSeat = new Scanner(System.in);
    static int seatNumber, rowNumber, colNumber, cancelSeatNumber, countAvailable=30, countBooked=0;

    static void bookSeat(){
        System.out.println("Please enter the seat number you want to book:\n" +
                "Please note that Ex: 12 where “1” represents No. of row and “2” represents No. of column");
        seatNumber = inputSeat.nextInt();
        rowNumber = seatNumber/10 -1;
        colNumber = seatNumber%10 -1;
        while (rowNumber < 0 || rowNumber > 4 || colNumber < 0 || colNumber > 5){
            System.out.println("invalid seat number, Please enter valid seat number");
            seatNumber = inputSeat.nextInt();
            rowNumber = seatNumber/10 -1;
            colNumber = seatNumber%10 -1;
        }

        if (seats[rowNumber][colNumber] == 'O'){
            seats[rowNumber][colNumber] = 'X';
            System.out.println("you have successfully Booked the Seat");
            countBooked++;
            countAvailable--;
        }
        else {
            System.out.println("Seat number " + seatNumber + " is already booked!");
        }
        if (countBooked > (30*0.8)){
            System.out.println("Almost Full");
        }
    }

    static void cancelBooking(){
        System.out.println("Please enter the number of the seat you want to cancel:");
        cancelSeatNumber = inputSeat.nextInt();
        rowNumber = cancelSeatNumber /10 -1;
        colNumber = cancelSeatNumber %10 -1;
        while (rowNumber < 0 || rowNumber > 4 || colNumber < 0 || colNumber > 5){
            System.out.println("invalid seat number, Please enter valid seat number");
            cancelSeatNumber = inputSeat.nextInt();
            rowNumber = cancelSeatNumber /10 -1;
            colNumber = cancelSeatNumber %10 -1;
        }

        if (seats[rowNumber][colNumber] == 'X'){
            seats[rowNumber][colNumber] = 'O';
            System.out.println("you have successfully Cancelled the Seat");
            countAvailable++;
            countBooked--;
        }
        else {
            System.out.println("This seat number is NOT booked before in order to cancel it!");
        }
    }

    static void countSeats(){
        System.out.println("the number of available seats: " + countAvailable);
        System.out.println("the number of booked seats: " + countBooked);
    }

    public static void main(String[] args) {

        String[] movieNames = {"Superman","Avatar","Minecraft","Inside Out","F1"};
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j]='O';
            }
        }

        int menuchoice;
        do {
            System.out.println("1 Display Seats\n" +
                    "2 Book Seat\n" +
                    "3 Cancel Booking\n" +
                    "4 Show all movies.\n" +
                    "5 Show number of available and booked seats\n" +
                    "0 Exit");
            menuchoice = input.nextInt();
            switch (menuchoice){
                case 0:
                    System.out.println("Goodbye.... THANK YOU");
                    break;
                case 1:
                    for (int i = 0; i < seats.length; i++) {
                        for (int j = 0; j < seats[i].length; j++) {
                            if(seats[i][j]=='O'){System.out.println("seat "+ (i+1) + (j+1) +" is available");}
                            if(seats[i][j]=='X'){System.out.println("seat "+ (i+1) + (j+1) +" is Booked");}
                        }
                    }
                    break;
                case 2:
                    bookSeat();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    for (int i = 0; i < movieNames.length; i++) {
                        System.out.println("Movie name: "+movieNames[i]);
                    }
                    break;
                case 5:
                    countSeats();
                    break;
            }
        }while(menuchoice != 0);
    }
}