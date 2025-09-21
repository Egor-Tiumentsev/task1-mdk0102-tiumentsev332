package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ РАБОТЫ КЛАССА USERS ===\n");


        Users user1 = new Users("Анна", 25, Users.Gender.FEMALE);
        Users user2 = new Users("Петр", 30, Users.Gender.MALE);
        Users user3 = new Users("Ольга", 22, Users.Gender.FEMALE);
        Users user4 = new Users("Иван", 35, Users.Gender.MALE);
        Users user5 = new Users("Екатерина", 28, Users.Gender.FEMALE);

        Users.printAllUsers();

        Users.printMaleUsers();

        Users.printFemaleUsers();

        System.out.println("\nОбщее количество пользователей: " + Users.getTotalCount());

        System.out.printf("Средний возраст пользователей: %.1f лет%n", Users.getAverageAge());

        System.out.println("\n=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
    }
}