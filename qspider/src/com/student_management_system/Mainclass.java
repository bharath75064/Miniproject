package com.student_management_system;

import java.util.Scanner;
import com.student_management_system.view.StudentView;

public class Mainclass {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            System.out.println("1. Student CRUD");
            System.out.println("2. Teacher CRUD");
            System.out.println("3. Exit");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    StudentView.run();
                    break;
                case 2:
                    break;
                case 3:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid");
                    break;
            }
        }
    }
}
