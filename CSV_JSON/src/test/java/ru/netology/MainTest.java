package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Тест для listToJson
    @Test
    void listToJson() {
        // given
        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "Smith", "USA", 25),
                new Employee(2, "Inav", "Petrov", "RU", 23)
        );

        // when
        String json = Main.listToJson(employees);

        // then
        assertNotNull(json);
        assertTrue(json.contains("John"));
        assertTrue(json.contains("Smith"));
        assertTrue(json.contains("Inav"));
        assertTrue(json.contains("Petrov"));
        assertTrue(json.contains("25"));
        assertTrue(json.contains("23"));
    }

    // Тест для writeString
    @Test
    void writeString() {
        // given
        String json = "{\"id\": 1, \"firstName\": \"John\"}";
        String fileName = "test_write.json";

        // when
        Main.writeString(json, fileName);

        // then
        File file = new File(fileName);
        assertTrue(file.exists());
        assertTrue(file.length() > 0);

        // Проверяем содержимое
        try {
            String content = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
            assertEquals(json, content);
        } catch (Exception e) {
            fail("Error reading file: " + e.getMessage());
        }

        // Очистка
        file.delete();
    }

    // Тест для parseCSV
    @Test
    void parseCSV() {
        // given
        String[] columnMapping = {"id", "firstName", "lastName", "country", "age"};
        String fileName = "data.scv";

        // Создаем тестовый CSV файл если его нет
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                String csvContent = "1,John,Smith,USA,25\n2,Inav,Petrov,RU,23";
                Files.write(file.toPath(), csvContent.getBytes(StandardCharsets.UTF_8));
            }
        } catch (Exception e) {
            fail("Error creating test file: " + e.getMessage());
        }

        // when
        List<Employee> employees = Main.parseCSV(columnMapping, fileName);

        // then
        assertNotNull(employees);
        assertEquals(2, employees.size());

        Employee emp1 = employees.get(0);
        assertEquals(1, emp1.id);
        assertEquals("John", emp1.firstName);
        assertEquals("Smith", emp1.lastName);
        assertEquals("USA", emp1.country);
        assertEquals(25, emp1.age);

        Employee emp2 = employees.get(1);
        assertEquals(2, emp2.id);
        assertEquals("Inav", emp2.firstName);
        assertEquals("Petrov", emp2.lastName);
        assertEquals("RU", emp2.country);
        assertEquals(23, emp2.age);
    }

    // Тест для parseXML
    @Test
    void parseXML() {
        // given
        String fileName = "data.xml";

        // Создаем тестовый XML файл если его нет
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                String xmlContent = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                        "<staff>\n" +
                        "    <employee>\n" +
                        "        <id>1</id>\n" +
                        "        <firstName>John</firstName>\n" +
                        "        <lastName>Smith</lastName>\n" +
                        "        <country>USA</country>\n" +
                        "        <age>25</age>\n" +
                        "    </employee>\n" +
                        "    <employee>\n" +
                        "        <id>2</id>\n" +
                        "        <firstName>Inav</firstName>\n" +
                        "        <lastName>Petrov</lastName>\n" +
                        "        <country>RU</country>\n" +
                        "        <age>23</age>\n" +
                        "    </employee>\n" +
                        "</staff>";
                Files.write(file.toPath(), xmlContent.getBytes(StandardCharsets.UTF_8));
            }
        } catch (Exception e) {
            fail("Error creating test file: " + e.getMessage());
        }

        // when
        List<Employee> employees = Main.parseXML(fileName);

        // then
        assertNotNull(employees);
        assertEquals(2, employees.size());

        Employee emp1 = employees.get(0);
        assertEquals(1, emp1.id);
        assertEquals("John", emp1.firstName);
        assertEquals("Smith", emp1.lastName);
        assertEquals("USA", emp1.country);
        assertEquals(25, emp1.age);

        Employee emp2 = employees.get(1);
        assertEquals(2, emp2.id);
        assertEquals("Inav", emp2.firstName);
        assertEquals("Petrov", emp2.lastName);
        assertEquals("RU", emp2.country);
        assertEquals(23, emp2.age);
    }
}