package org.example;

import java.util.ArrayList;
import java.util.List;

public class Users {
    private static int nextId = 1;
    private int id;
    private String name;
    private int age;
    private Gender gender;
    private static List<Users> allUsers = new ArrayList<>();

    public enum Gender {
        MALE("мужской"),
        FEMALE("женский");

        private final String russianName;

        Gender(String russianName) {
            this.russianName = russianName;
        }

        public String getRussianName() {
            return russianName;
        }
    }

    public Users(String name, int age, Gender gender) {
        this.id = nextId++;
        this.name = name;
        this.age = age;
        this.gender = gender;
        allUsers.add(this);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public Gender getGender() { return gender; }

    public static List<Users> getAllUsers() {
        return new ArrayList<>(allUsers);
    }

    public static void printAllUsers() {
        if (allUsers.isEmpty()) {
            System.out.println("Список пользователей пуст.");
            return;
        }

        System.out.println("Список всех пользователей:");
        System.out.println("ID | Имя | Возраст | Пол");
        System.out.println("------------------------");

        for (Users user : allUsers) {
            System.out.printf("%-2d | %-10s | %-6d | %-10s%n",
                    user.getId(),
                    user.getName(),
                    user.getAge(),
                    user.getGender().getRussianName());
        }
    }

    public static void printMaleUsers() {
        System.out.println("\nМужчины:");
        boolean hasMales = false;
        for (Users user : allUsers) {
            if (user.getGender() == Gender.MALE) {
                System.out.println(" - " + user.getName() + ", " + user.getAge() + " лет");
                hasMales = true;
            }
        }
        if (!hasMales) {
            System.out.println("Мужчин нет в списке");
        }
    }

    public static void printFemaleUsers() {
        System.out.println("\nЖенщины:");
        boolean hasFemales = false;
        for (Users user : allUsers) {
            if (user.getGender() == Gender.FEMALE) {
                System.out.println(" - " + user.getName() + ", " + user.getAge() + " лет");
                hasFemales = true;
            }
        }
        if (!hasFemales) {
            System.out.println("Женщин нет в списке");
        }
    }

    public static int getTotalCount() {
        return allUsers.size();
    }

    public static double getAverageAge() {
        if (allUsers.isEmpty()) return 0;

        int sum = 0;
        for (Users user : allUsers) {
            sum += user.getAge();
        }
        return (double) sum / allUsers.size();
    }

    public static Users getUserById(int id) {
        for (Users user : allUsers) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    public static void clearAllUsers() {
        allUsers.clear();
        nextId = 1;
    }
}