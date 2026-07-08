package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.Arrays;
import java.util.List;

public class MainTest {

    @Test
    public void testListToJson() {
        // given
        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "Smith", "USA", 25)
        );

        // when
        String json = Main.listToJson(employees);  // <-- должно работать

        // then
        Assertions.assertTrue(json.contains("John"));
        Assertions.assertTrue(json.contains("Smith"));
        Assertions.assertTrue(json.contains("25"));
    }

    @Test
    public void testWriteString() {
        // given
        String json = "{\"id\": 1, \"firstName\": \"John\"}";
        String fileName = "test.json";

        // when
        Main.writeString(json, fileName);

        // then
        File file = new File(fileName);
        Assertions.assertTrue(file.exists());

        // Очистка
        file.delete();
    }

    @Test
    public void testEmployee() {
        // given
        long id = 1;
        String firstName = "John";
        String lastName = "Smith";
        String country = "USA";
        int age = 25;

        // when
        Employee emp = new Employee(id, firstName, lastName, country, age);

        // then
        Assertions.assertEquals(id, emp.id);
        Assertions.assertEquals(firstName, emp.firstName);
        Assertions.assertEquals(lastName, emp.lastName);
        Assertions.assertEquals(country, emp.country);
        Assertions.assertEquals(age, emp.age);
    }
}