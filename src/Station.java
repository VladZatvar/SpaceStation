import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Station {
    private String name;
    private List<Module> modules;
    private List<String> crew;

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";

    public Station(String name) {
        this.name = name;
        this.modules = new ArrayList<>();
        this.crew = new ArrayList<>();
    }

    public void addModule(Module module) {
        modules.add(module);
    }

    public void addCrewMember(String crewMember) {
        crew.add(crewMember);
    }

    // --- Звільнення члена екіпажу ---
    public void removeCrewMember(int index) throws StationException {
        // Перевіряємо, чи це не командир (він завжди перший у списку, тобто має індекс 0)
        if (index == 0) {
            throw new StationException("Бунт на кораблі! Неможливо звільнити Командира станції!");
        }
        // Перевіряємо, чи існує взагалі людина під таким номером
        if (index < 0 || index >= crew.size()) {
            throw new StationException("Невірний номер. Такого члена екіпажу немає на станції.");
        }

        // Видаляємо людину зі списку та запам'ятовуємо її ім'я
        String removedName = crew.remove(index);
        System.out.println(ANSI_GREEN + "Член екіпажу '" + removedName + "' успішно покинув станцію." + ANSI_RESET);
    }


    public List<String> getCrew() {
        return crew;
    }

    public List<Module> getModules() {
        return modules;
    }

    public void saveStateToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("--- Статус станції '" + name + "' ---\n");
            writer.write("Екіпаж (" + crew.size() + " осіб):\n");
            for (String member : crew) {
                writer.write("- " + member + "\n");
            }
            writer.write("\nМодулі:\n");
            for (Module m : modules) {
                String status = m.isWorking() ? "ПРАЦЮЄ" : "ВИМКНЕНО";
                writer.write("- " + m.getName() + " [" + status + "]\n");
            }
        } catch (IOException e) {
            System.out.println(ANSI_RED + "Помилка при збереженні у файл: " + e.getMessage() + ANSI_RESET);
        }
    }

    public class Monitor {
        public void checkStatus() {
            System.out.println("\n----------------------------------------");
            System.out.println("СТАТУС СТАНЦІЇ '" + name + "'");
            System.out.println("Екіпаж: " + crew.size() + " осіб.");
            System.out.println("Модулі:");
            for (Module m : modules) {
                String statusColor = m.isWorking() ? ANSI_GREEN + "ПРАЦЮЄ" + ANSI_RESET : ANSI_RED + "ВИМКНЕНО" + ANSI_RESET;
                System.out.println("- " + m.getName() + " [" + statusColor + "]");
            }
            System.out.println("----------------------------------------");
        }
    }
}