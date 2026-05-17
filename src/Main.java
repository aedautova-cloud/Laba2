package test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.io.IOException;

public class Main {
    protected static Scanner scan = new Scanner(System.in);
    protected static String mysqlURL = "jdbc:mysql://localhost:3306/test2"; // Адрес подключения к MySQL
    protected static String string1 = "";
    protected static String string2 = "";
    static {
        System.out.println("Введите название таблицы из вашей базы данных: ");
    }
    protected static String tablename = scan.nextLine();
    protected static Connection conn;
    static {
        try {
            conn = DriverManager.getConnection(mysqlURL, "root", "Lenovo5");
            System.out.println("Подключение прошло успешно!");
        }
        catch (SQLException e) {
            System.out.println("Не удалось подключиться к базе данных.");
        }
    }
    public static void main(String[] args) {
        int choice = 0;

        while (choice != 8) {
            System.out.println("\n===== МЕНЮ =====");
            System.out.println("1. Вывести все таблицы из MySQL");
            System.out.println("2. Создать таблицу в MySQL");
            System.out.println("3. Ввести две строки");
            System.out.println("4. Подсчитать размер строк");
            System.out.println("5. Объединить строки");
            System.out.println("6. Сравнить строки");
            System.out.println("7. Сохранить все данные в файл (Excel)");
            System.out.println("8. Выход");
            System.out.print("Выберите пункт меню: ");

            choice = scan.nextInt();
            scan.nextLine(); // очистка буфера

            if (choice == 1) {
                showAllTables();
            }
            else if (choice == 2) {
                createTable();
            }
            else if (choice == 3) {
                inputStrings();
            }
            else if (choice == 4) {
                countLength();
            }
            else if (choice == 5) {
                concatenateStrings();
            }
            else if (choice == 6) {
                compareStrings();
            }
            else if (choice == 7) {
                saveToExcel();
            }
            else if (choice == 8) {
                System.out.println("Программа завершена!");
            }
            else {
                System.out.println("Неверный пункт меню!");
            }
        }

        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.out.println("Ошибка закрытия соединения");
        }
        scan.close();
    }

    // вывести все таблицы
    public static void showAllTables() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SHOW TABLES");
            System.out.println("\nТаблицы в базе данных:");
            while (rs.next()) {
                System.out.println("- " + rs.getString(1));
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // создать таблицу
    public static void createTable() {
        System.out.print("Введите имя новой таблицы: ");
        String tableName = scan.nextLine();

        try {
            Statement stmt = conn.createStatement();

            // Проверяем, какую таблицу создаём
            if (tableName.equals("string_results")) {
                // Создаём таблицу для строк с правильными колонками
                stmt.execute("CREATE TABLE IF NOT EXISTS " + tableName + " (" + "id INT AUTO_INCREMENT PRIMARY KEY, " + "operation VARCHAR(50), " + "string1 VARCHAR(500), " + "string2 VARCHAR(500), " + "result VARCHAR(1000), " + "info VARCHAR(100))");
                System.out.println("Таблица '" + tableName + "' создана с правильными колонками!");
            }

            stmt.close();
        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // ввести две строки
    public static void inputStrings() {
        System.out.println("\nВведите первую строку (не менее 50 символов):");
        string1 = scan.nextLine();

        System.out.println("Введите вторую строку (не менее 50 символов):");
        string2 = scan.nextLine();

        System.out.println("\nВы ввели:");
        System.out.println("Строка 1: " + string1);
        System.out.println("Строка 2: " + string2);

        // сохраняем в базу
        try {
            Statement stmt = conn.createStatement();
            stmt.execute("INSERT INTO string_results (operation, string1, string2, result, info) " + "VALUES ('Ввод строк', '" + string1.replace("'", "''") + "', '" + string2.replace("'", "''") + "', 'введено', 'две строки')");
            stmt.close();
            System.out.println("Строки сохранены в базу данных!");
        } catch (SQLException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    // подсчитать размер строк
    public static void countLength() {
        if (string1.isEmpty() || string2.isEmpty()) {
            System.out.println("Сначала введите строки (пункт 3)!");
            return;
        }

        int len1 = string1.length();
        int len2 = string2.length();

        System.out.println("\nРазмер строк:");
        System.out.println("Длина первой строки: " + len1 + " символов");
        System.out.println("Длина второй строки: " + len2 + " символов");

        // сохраняем в базу
        try {
            Statement stmt = conn.createStatement();
            stmt.execute("INSERT INTO string_results (operation, string1, string2, result, info) " + "VALUES ('Длина строк', '" + string1.replace("'", "''") + "', '" + string2.replace("'", "''") + "', '" + (len1 + len2) + "', 'общая длина')");
            stmt.close();
            System.out.println("Результат сохранен в базу данных!");
        } catch (SQLException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

     // объединить строки
     public static void concatenateStrings() {
        if (string1.isEmpty() || string2.isEmpty()) {
            System.out.println("Сначала введите строки (пункт 3)!");
            return;
        }

        String result = string1 + string2;

        System.out.println("\nОбъединенная строка:");
        System.out.println(result);

        // сохраняем в базу
         try {
             Statement stmt = conn.createStatement();
             stmt.execute("INSERT INTO string_results (operation, string1, string2, result, info) " + "VALUES ('Объединение', '" + string1.replace("'", "''") + "', '" + string2.replace("'", "''") + "', '" + result.replace("'", "''") + "', 'конкатенация')");
             stmt.close();
             System.out.println("Результат сохранен в базу данных!");
         } catch (SQLException e) {
             System.out.println("Ошибка сохранения: " + e.getMessage());
         }
    }

    // сравнить строки
    public static void compareStrings() {
        if (string1.isEmpty() || string2.isEmpty()) {
            System.out.println("Сначала введите строки (пункт 3)!");
            return;
        }

        int comparison = string1.compareTo(string2);
        String result;

        if (comparison == 0) {
            result = "Строки равны";
        } else if (comparison < 0) {
            result = "Первая строка меньше второй";
        } else {
            result = "Первая строка больше второй";
        }

        System.out.println("\nРезультат сравнения:");
        System.out.println(result);
        System.out.println("Код сравнения: " + comparison);

        // сохраняем в базу
        try {
            Statement stmt = conn.createStatement();
            stmt.execute("INSERT INTO string_results (operation, string1, string2, result, info) " + "VALUES ('Сравнение', '" + string1.replace("'", "''") + "', '" + string2.replace("'", "''") + "', '" + result + "', 'compareTo')");
            stmt.close();
            System.out.println("Результат сохранен в базу данных!");
        } catch (SQLException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    // сохранить в Excel (CSV формат)
    public static void saveToExcel() {
        String filename = "results.csv";

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM string_results");

            // Используем FileWriter с UTF-8 и BOM
            java.io.OutputStreamWriter writer = new java.io.OutputStreamWriter(
                    new java.io.FileOutputStream(filename),
                    "UTF-8"
            );

            // Добавляем BOM (Byte Order Mark) для Excel
            writer.write("\uFEFF");

            // Записываем заголовок
            writer.write("ID;Операция;Строка1;Строка2;Результат;Информация\n");

            int count = 0;
            while (rs.next()) {
                int id = rs.getInt("id");
                String operation = rs.getString("operation");
                String str1 = rs.getString("string1");
                String str2 = rs.getString("string2");
                String result = rs.getString("result");
                String info = rs.getString("info");

                // Очищаем данные
                if (str1 != null) str1 = str1.replace("\n", " ").replace(";", ",");
                if (str2 != null) str2 = str2.replace("\n", " ").replace(";", ",");
                if (result != null) result = result.replace("\n", " ").replace(";", ",");

                writer.write(id + ";" + operation + ";" + str1 + ";" + str2 + ";" + result + ";" + info + "\n");
                count++;
            }

            writer.close();
            stmt.close();

            System.out.println("\n✓ Данные сохранены в файл: " + filename);
            System.out.println("✓ Всего записей: " + count);
            System.out.println("✓ Откройте файл двойным кликом!");

        } catch (SQLException e) {
            System.out.println("Ошибка БД: " + e.getMessage());
        } catch (java.io.UnsupportedEncodingException e) {
            System.out.println("Ошибка кодировки: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка файла: " + e.getMessage());
        }
    }
}

