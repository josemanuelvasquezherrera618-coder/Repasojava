package application;

import java.util.ArrayList;
import java.util.List;

public class Main {

    final static void CURRENT_YEAR = 2026;

    public static void main(String[] args) {

        final String GREETING_MESSAGE = "Saludo estudiantes de Java"

        String[] namesStudents = {"Juan", "Maria", "Pedro", "Ana", "Luis"};
        int[] birthYears {2000, 1998, 2002, 1995, 2001};

        List<int[]> agesStudentList = new ArrayList<>();


    }

    void showMessage(String message) {
        System.out.println(message);
    }
    static int calcutateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }
}







