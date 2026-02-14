package application;

import java.util.ArrayList;
import java.util.List;

public class Main { // 'M' Mayúscula

    final static int CURRENT_YEAR = 2026;
    static List<Integer> agesStudentList = new ArrayList<>();

    public static void main(String[] args) {
        final String GREETING_MESSAGE = "Saludos estudiantes de Java";
        String[] namesStudents = {"Juan", "Maria", "Pedro", "Ana", "Luis"};
        int[] birthYears = {2000, 1998, 2002, 1995, 2001};

        showMessage(GREETING_MESSAGE);
        fillAgesList(birthYears);

        // Llamamos al nuevo método para mostrar los datos
        listStudents(namesStudents, agesStudentList);
    }

    static void showMessage(String message) {
        System.out.println(message);
    }

    static int calcutateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }

    static List<Integer> fillAgesList(int[] birthYears) {
        for (int birthYear : birthYears) {
            int age = calcutateAge(birthYear);
            agesStudentList.add(age);
        }
        return agesStudentList;
    }


    static void listStudents(String[] namesStudents, List<Integer> agesStudentList) {
        System.out.println("--- Lista de estudiantes ---");
        for (int i = 0; i < namesStudents.length; i++) {
            System.out.println(namesStudents[i] + " - edad " + agesStudentList.get(i));
        }
    }
}






