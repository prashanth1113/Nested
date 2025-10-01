package Statements;

public class Nested_statement {

    public static void main(String[] args) {
        int age = -1;
        boolean id = false;

        if (age > 0) {

            if (age >= 18) {
                if (id == true) {
                    System.out.println("You are eligible to vote");
                } else {
                    System.out.println("Bring the ID card");

                }

            } else {
                System.out.println("You are not eligible to vote");
            }
            }else {
            System.out.println("Please enter correct age");
        }
    }
}