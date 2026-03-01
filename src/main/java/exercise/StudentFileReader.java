package main.java.exercise;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StudentFileReader {

    public static List<Student> readStudentsFromFile() {

        InputStream inputStream = Main.class
                .getClassLoader()
                .getResourceAsStream("students.txt");

        if (inputStream == null) {
            throw new IllegalArgumentException("Файл students.txt не найден в resources");
        }

        List<String> lines = new BufferedReader(
                new InputStreamReader(inputStream)
        ).lines().toList();

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < lines.size(); ) {

            String name = lines.get(i++).trim();
            if (name.isEmpty()) {
                continue;
            }

            String booksLine = lines.get(i++).trim();

            List<Book> books = Arrays.stream(booksLine.split(";"))
                    .map(bookStr -> {
                        String[] parts = bookStr.split(",");
                        return new Book(
                                parts[0].trim(),
                                Integer.parseInt(parts[1].trim()),
                                Integer.parseInt(parts[2].trim())
                        );
                    })
                    .toList();

            students.add(new Student(name, books));
        }

        return students;
    }
}