import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Клас Station описує космічну станцію.
// Він агрегує модулі станції та зберігає список екіпажу.
public class Station {

    // Назва станції.
    private String name;

    // Колекція модулів станції.
    // Це приклад агрегації: станція має список модулів.
    private List<Module> modules;

    // Колекція членів екіпажу.
    // Для простоти екіпаж зберігається як список рядків.
    private List<String> crew;

    // ANSI-коди кольорів для виведення статусу в консоль.
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";

    // Конструктор створює станцію з назвою.
    // Також одразу створюються порожні списки модулів та екіпажу.
    public Station(String name) {
        this.name = name;
        this.modules = new ArrayList<>();
        this.crew = new ArrayList<>();
    }

    // Додає модуль до списку модулів станції.
    public void addModule(Module module) {
        modules.add(module);
    }

    // Додає нового члена екіпажу до списку.
    public void addCrewMember(String crewMember) {
        crew.add(crewMember);
    }

    // Видаляє члена екіпажу за індексом.
    // Метод може кинути власний виняток StationException.
    public void removeCrewMember(int index) throws StationException {
        // Командир завжди знаходиться першим у списку, тобто має індекс 0.
        // За логікою програми командира не можна звільнити.
        if (index == 0) {
            throw new StationException("Бунт на кораблі! Неможливо звільнити Командира станції!");
        }

        // Перевіряємо, чи існує член екіпажу з таким номером.
        if (index < 0 || index >= crew.size()) {
            throw new StationException("Невірний номер. Такого члена екіпажу немає на станції.");
        }

        // Якщо перевірки пройдені, видаляємо члена екіпажу зі списку.
        String removedName = crew.remove(index);
        System.out.println(ANSI_GREEN + "Член екіпажу '" + removedName + "' успішно покинув станцію." + ANSI_RESET);
    }

    // Повертає список екіпажу.
    // Метод використовується в Main.java для відображення екіпажу.
    public List<String> getCrew() {
        return crew;
    }

    // Повертає список модулів станції.
    // Метод використовується в Main.java для вмикання або вимикання всіх модулів.
    public List<Module> getModules() {
        return modules;
    }

    // Зберігає поточний стан станції у локальний текстовий файл.
    // У файл записується склад екіпажу та стан кожного модуля.
    public void saveStateToFile(String filename) {
        // try-with-resources автоматично закриває FileWriter після завершення запису.
        // new FileWriter(filename) перезаписує файл актуальним станом станції.
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("--- Статус станції '" + name + "' ---\n");

            // Записуємо екіпаж.
            writer.write("Екіпаж (" + crew.size() + " осіб):\n");
            for (String member : crew) {
                writer.write("- " + member + "\n");
            }

            // Записуємо список модулів та їхній стан.
            writer.write("\nМодулі:\n");
            for (Module m : modules) {
                String status = m.isWorking() ? "ПРАЦЮЄ" : "ВИМКНЕНО";
                writer.write("- " + m.getName() + " [" + status + "]\n");
            }
        } catch (IOException e) {
            // IOException може виникнути, якщо файл неможливо створити або записати.
            System.out.println(ANSI_RED + "Помилка при збереженні у файл: " + e.getMessage() + ANSI_RESET);
        }
    }

    // Внутрішній клас Monitor.
    // Він має доступ до полів зовнішнього класу Station:
    // name, crew, modules.
    // Його задача — показувати поточний стан станції.
    public class Monitor {

        // Виводить у консоль стан станції:
        // назву, кількість членів екіпажу та стан кожного модуля.
        public void checkStatus() {
            System.out.println("\n----------------------------------------");
            System.out.println("СТАТУС СТАНЦІЇ '" + name + "'");
            System.out.println("Екіпаж: " + crew.size() + " осіб.");
            System.out.println("Модулі:");

            // Проходимо по всіх модулях і показуємо їхній стан.
            for (Module m : modules) {
                String statusColor = m.isWorking()
                        ? ANSI_GREEN + "ПРАЦЮЄ" + ANSI_RESET
                        : ANSI_RED + "ВИМКНЕНО" + ANSI_RESET;

                System.out.println("- " + m.getName() + " [" + statusColor + "]");
            }

            System.out.println("----------------------------------------");
        }
    }
}