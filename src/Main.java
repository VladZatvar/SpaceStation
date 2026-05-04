import java.util.Scanner;
import java.util.List;

/**
 * Ім'я: Затварський Владислав Іванович ІН-24
 * Дисципліна: Об'єктно-орієнтоване програмування на мові Java
 * Назва завдання: Завдання 1. Космічна станція
 * Кінцевий термін подання: -
 * Витрачений час: ~2 години
 * Ствердження: Це моя власна робота, виконана самостійно без недозволеної допомоги.
 *
 * Опис програми:
 * Програма моделює роботу космічної станції. Клас Station агрегує
 * різні модулі (житловий, науковий, енергетичний) та керує екіпажем.
 * Реалізовано власні класи, інтерфейси, обробку виняткових ситуацій,
 * перевірку даних від користувача (інтерактивне меню) та збереження у файл.
 */

public class Main {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_GRAY = "\u001B[90m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";

    public static void main(String[] args) {
        Station myStation = new Station("СумДУ-Орбіта");
        myStation.addCrewMember("Командир Владислав");
        myStation.addCrewMember("Інженер Олексій");

        Module resModule = new ResidentialModule("Альфа (Житловий)");
        Module nrgModule = new EnergyModule("Гамма (Енергетичний)");
        Module sciModule = new ScientificModule("Бета (Науковий)");

        myStation.addModule(resModule);
        myStation.addModule(nrgModule);
        myStation.addModule(sciModule);

        Station.Monitor monitor = myStation.new Monitor();
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            monitor.checkStatus();

            System.out.println(ANSI_GRAY + "Оберіть дію:" + ANSI_RESET);
            System.out.println(ANSI_CYAN + "1" + ANSI_RESET + ANSI_GRAY + " - Оновити статус" + ANSI_RESET);
            System.out.println(ANSI_CYAN + "2" + ANSI_RESET + ANSI_GRAY + " - Управління модулями" + ANSI_RESET);
            System.out.println(ANSI_CYAN + "3" + ANSI_RESET + ANSI_GRAY + " - Екіпаж" + ANSI_RESET);
            System.out.println(ANSI_CYAN + "0" + ANSI_RESET + ANSI_GRAY + " - Зберегти та вийти" + ANSI_RESET);
            System.out.print(ANSI_GRAY + "Ваш вибір: " + ANSI_RESET);

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        break;
                    case "2":
                        manageModules(scanner, myStation, resModule, nrgModule, sciModule);
                        break;
                    case "3":
                        manageCrew(scanner, myStation);
                        break;
                    case "0":
                        myStation.saveStateToFile("station_status.txt");
                        isRunning = false;
                        System.out.println(ANSI_CYAN + "\nПрограму безпечно завершено. Дані збережено." + ANSI_RESET);
                        break;
                    default:
                        System.out.println(ANSI_RED + "ПОМИЛКА: Невідома команда. Спробуйте ще раз." + ANSI_RESET);
                }
            } catch (StationException e) {
                System.out.println(ANSI_RED + "\nСИСТЕМНЕ ПОВІДОМЛЕННЯ: " + e.getMessage() + ANSI_RESET);
            }
        }
        scanner.close();
    }

    // --- ПІДМЕНЮ: Управління модулями (Динамічне) ---
    private static void manageModules(Scanner scanner, Station station, Module res, Module nrg, Module sci) throws StationException {
        System.out.println(ANSI_GRAY + "\n--- УПРАВЛІННЯ МОДУЛЯМИ ---" + ANSI_RESET);

        if (res.isWorking()) {
            System.out.println(ANSI_CYAN + "1" + ANSI_RESET + ANSI_GRAY + " - Вимкнути Житловий" + ANSI_RESET);
        } else {
            System.out.println(ANSI_CYAN + "1" + ANSI_RESET + ANSI_GRAY + " - Увімкнути Житловий" + ANSI_RESET);
        }

        if (nrg.isWorking()) {
            System.out.println(ANSI_CYAN + "2" + ANSI_RESET + ANSI_GRAY + " - Вимкнути Енергетичний" + ANSI_RESET);
        } else {
            System.out.println(ANSI_CYAN + "2" + ANSI_RESET + ANSI_GRAY + " - Увімкнути Енергетичний" + ANSI_RESET);
        }

        if (sci.isWorking()) {
            System.out.println(ANSI_CYAN + "3" + ANSI_RESET + ANSI_GRAY + " - Вимкнути Науковий" + ANSI_RESET);
        } else {
            System.out.println(ANSI_CYAN + "3" + ANSI_RESET + ANSI_GRAY + " - Увімкнути Науковий" + ANSI_RESET);
        }

        System.out.println(ANSI_CYAN + "8" + ANSI_RESET + ANSI_GRAY + " - Увімкнути ВСІ модулі" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "9" + ANSI_RESET + ANSI_GRAY + " - Вимкнути ВСІ модулі" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "0" + ANSI_RESET + ANSI_GRAY + " - Назад" + ANSI_RESET);
        System.out.print(ANSI_GRAY + "Вибір: " + ANSI_RESET);

        String modChoice = scanner.nextLine();
        switch (modChoice) {
            case "1": if (res.isWorking()) res.turnOff(); else res.turnOn(); break;
            case "2": if (nrg.isWorking()) nrg.turnOff(); else nrg.turnOn(); break;
            case "3": if (sci.isWorking()) sci.turnOff(); else sci.turnOn(); break;
            case "8": turnAllOn(station); break;
            case "9": turnAllOff(station); break;
            case "0": break;
            default: System.out.println(ANSI_RED + "Невідома команда." + ANSI_RESET);
        }
    }

    private static void turnAllOn(Station station) throws StationException {
        List<Module> mods = station.getModules();
        boolean allWorking = true;
        for (Module m : mods) {
            if (!m.isWorking()) allWorking = false;
        }
        if (allWorking) throw new StationException("Всі модулі вже увімкнені! Немає що вмикати.");
        for (Module m : mods) {
            if (!m.isWorking()) m.turnOn();
        }
        System.out.println(ANSI_GREEN + "Усі модулі успішно запущено!" + ANSI_RESET);
    }

    private static void turnAllOff(Station station) throws StationException {
        List<Module> mods = station.getModules();
        boolean allOff = true;
        for (Module m : mods) {
            if (m.isWorking()) allOff = false;
        }
        if (allOff) throw new StationException("Всі модулі вже вимкнені! Немає що зупиняти.");
        for (Module m : mods) {
            if (m.isWorking()) m.turnOff();
        }
        System.out.println(ANSI_GREEN + "Усі модулі безпечно зупинено!" + ANSI_RESET);
    }

    // --- ПІДМЕНЮ: Екіпаж ---
    private static void manageCrew(Scanner scanner, Station station) throws StationException {
        System.out.println(ANSI_GRAY + "\n--- УПРАВЛІННЯ ЕКІПАЖЕМ ---" + ANSI_RESET);
        System.out.println("Поточний склад екіпажу:");

        List<String> currentCrew = station.getCrew();
        for (int i = 0; i < currentCrew.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + currentCrew.get(i));
        }

        System.out.println(ANSI_CYAN + "\n1" + ANSI_RESET + ANSI_GRAY + " - Додати нового члена екіпажу" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "2" + ANSI_RESET + ANSI_GRAY + " - Звільнити члена екіпажу" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "0" + ANSI_RESET + ANSI_GRAY + " - Назад до головного меню" + ANSI_RESET);
        System.out.print(ANSI_GRAY + "Вибір: " + ANSI_RESET);

        String crewChoice = scanner.nextLine();


        switch (crewChoice) {
            case "1":
                System.out.print(ANSI_GRAY + "Введіть ім'я та посаду: " + ANSI_RESET);
                String name = scanner.nextLine();
                station.addCrewMember(name);
                System.out.println(ANSI_GREEN + "Новий член екіпажу успішно прибув на станцію!" + ANSI_RESET);
                break;
            case "2":
                System.out.print(ANSI_GRAY + "Введіть НОМЕР члена екіпажу для звільнення: " + ANSI_RESET);
                try {
                    int indexToFire = Integer.parseInt(scanner.nextLine()) - 1;
                    station.removeCrewMember(indexToFire);
                } catch (NumberFormatException e) {
                    System.out.println(ANSI_RED + "ПОМИЛКА: Будь ласка, введіть число." + ANSI_RESET);
                }
                break;
            case "0":
                // Нічого не робимо, просто повертаємось
                break;
            default:
                // Відловлюємо будь-який неправильний ввід (літери, інші цифри тощо)
                System.out.println(ANSI_RED + "ПОМИЛКА: Невідома команда в меню екіпажу. Спробуйте ще раз." + ANSI_RESET);
                break;
        }
    }
}