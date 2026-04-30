package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {



    static void main() {
//        printResult(7);  // 👈 call it here
        String[] names = {"daniel", "dorotea", "margarita", "Amelia", "Misandra"};
        //this is a for loop in java which is written the same than the for(each)
//        for (int i = 0; i < names.length; i++) {
//            System.out.println(names[i]);
//        }
//        System.out.println("Total Names: " + names.length);
//
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println("the number of names is " +  names.length );


        double[] prices = {10.5, 25.0, 8.75, 50.0, 3.99};

        for (int i = 0; i < prices.length; i++) {
            System.out.println("Position " + i + ": " + prices[i]);
        }

        double total = 0;
        for (double price : prices) {
            total = total + price;

        }
        System.out.println("Total " + total);



        String sentence = "  Hello from Java  ";
        String result = sentence.trim().toUpperCase().replace("JAVA", "NAIT");
        System.out.println(result);



        //🏋️ Exercise 9
        //
        //Crea un ArrayList de 4 ciudades
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Quilpue");
        cities.add("Villa Alemana");
        cities.add("Olmue");
        cities.add("Quillota");

//        ArrayList<String> cities = new ArrayList<>(Arrays.asList("Quilpue", "Villa Alemana", "Olmue", "Quillota"));

        //Agrega una ciudad más con .add()
        cities.add("Valparaiso");
        //Elimina una con .remove()
        cities.remove(0);
        //Imprime todas con for-each
        for  (String city : cities) {
            System.out.println(city);
        }
        System.out.println("Total cities: " + cities.size());


        try {
            int resultado = 10 / 0;

        }catch (ArithmeticException e) {
            System.out.println("Error: No puedes dividir por cero! " + e.getMessage());
        } finally {
            System.out.println("Operacion Terminada.");
        }
        String[] students = {"Daniel", "Ana", "Carlos"};
        int[] grades = {85, 92, 78};

        for (int i = 0; i < students.length; i++) {
           System.out.println("Grade " +students[i] + ": " + grades[i] );
        }

        String[] teams = {"Team A", "Team B", "Team C"};
        String[] players = {"Daniel", "Ana", "Carlos"};

        for (int i = 0; i < teams.length; i++) {
            for (int j = 0; j < players.length; j++) {
                System.out.println(teams[i]  + " - " + players[j]);
            }
        }

        int[] temperatures = {18, 22, 15, 30, 25, 10, 28};
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("Day " + (i + 1) + " : " + temperatures[i]);

        }
        int max = temperatures[0]; // empieza asumiendo que el primero es el más alto
        for (int temp : temperatures) {
            if (temp > max) {
                max = temp;
            }


        }
        System.out.println("Max: " + max);

    }

//        for (double price : prices) {
//            System.out.println(price);
//            System.out.println("position "  +  prices.length);
//        }






//    static boolean isEven(int number) {
//        return number % 2 == 0;
//    }
//
//    static void printResult(int number) {
//        if (isEven(number)) {
//            System.out.println(number + " is even");
//        } else {
//            System.out.println(number + " is odd");
//        }
//    }

}