package application;

public class Main {

    public static void  main(String[] args) {
        System.out.println("Hello, world");
        String name;
        int age;
        boolean male ;
        int BIRTH_YEAR = 2007;

        name = "José";
        age = 18;
        male = true;

        BIRTH_YEAR = 2008;


        System.out.println("my name is " + name);
        System.out.println("I am " + age + "year old");
        System.out.println("Am i male? " + male);

        int currentYear = 2026;
        int calculatedAge = currentYear - BIRTH_YEAR;
        System.out.println("Calculated age " + calculatedAge);


        for (int i = 1; i < 11; i++)
            System.out.println("interation: " + i);
    }
}
