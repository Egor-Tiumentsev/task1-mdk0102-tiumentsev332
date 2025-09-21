import org.example.Users;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class UsersTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        Users.clearAllUsers();
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    void testPrintAllUsersEmptyList() {
        Users.printAllUsers();
        String output = outputStream.toString();
        assertTrue(output.contains("Список пользователей пуст."));
    }

    @Test
    void testPrintAllUsersWithData() {
        new Users("Анна", 25, Users.Gender.FEMALE);
        new Users("Петр", 30, Users.Gender.MALE);

        Users.printAllUsers();
        String output = outputStream.toString();

        assertTrue(output.contains("Список всех пользователей:"));
        assertTrue(output.contains("Анna"));
        assertTrue(output.contains("Петр"));
        assertTrue(output.contains("25"));
        assertTrue(output.contains("30"));
        assertTrue(output.contains("женский"));
        assertTrue(output.contains("мужской"));
    }

    @Test
    void testPrintMaleUsers() {
        new Users("Анна", 25, Users.Gender.FEMALE);
        new Users("Петр", 30, Users.Gender.MALE);

        Users.printMaleUsers();
        String output = outputStream.toString();

        assertTrue(output.contains("Мужчины:"));
        assertTrue(output.contains("Петр"));
        assertTrue(output.contains("30"));
        assertFalse(output.contains("Анна"));
    }

    @Test
    void testPrintFemaleUsers() {
        new Users("Анна", 25, Users.Gender.FEMALE);
        new Users("Петр", 30, Users.Gender.MALE);

        Users.printFemaleUsers();
        String output = outputStream.toString();

        assertTrue(output.contains("Женщины:"));
        assertTrue(output.contains("Анна"));
        assertTrue(output.contains("25"));
        assertFalse(output.contains("Петр"));
    }

    @Test
    void testGetTotalCount() {
        assertEquals(0, Users.getTotalCount());
        new Users("Анна", 25, Users.Gender.FEMALE);
        assertEquals(1, Users.getTotalCount());
        new Users("Петр", 30, Users.Gender.MALE);
        assertEquals(2, Users.getTotalCount());
    }

    @Test
    void testGetAverageAge() {
        assertEquals(0.0, Users.getAverageAge());
        new Users("Анна", 25, Users.Gender.FEMALE);
        assertEquals(25.0, Users.getAverageAge());
        new Users("Петр", 30, Users.Gender.MALE);
        assertEquals(27.5, Users.getAverageAge());
    }
}