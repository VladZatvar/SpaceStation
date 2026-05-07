import java.util.Scanner;
import java.util.List;

/**
 * Ім'я: Затварський Владислав Іванович, ІН-24
 * Дисципліна: Об'єктно-орієнтоване програмування на мові Java
 * Назва завдання: Завдання 1. Космічна станція
 * Кінцевий термін подання: -
 * Витрачений час: ~2 години
 * Ствердження: Завдання виконано особисто мною.
 * Під час підготовки використовувався інструмент ШІ як допоміжний засіб
 * для пояснення логіки, перевірки структури та оформлення коду.
 *
 * Опис програми:
 * Програма моделює роботу космічної станції. Клас Station агрегує
 * різні модулі станції: житловий, енергетичний та науковий.
 * Також програма дозволяє керувати екіпажем, переглядати стан модулів,
 * обробляти виняткові ситуації та зберігати фінальний стан станції
 * у локальний текстовий файл station_status.txt.
 */

public class Main {
    // ANSI-коди кольорів для красивого виведення тексту в консоль.
    // RESET повертає стандартний колір після використання іншого кольору.
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_GRAY = "\u001B[90m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";

    public static void main(String[] args) {
        // Створюємо головний об'єкт космічної станції.
        // Саме клас Station агрегує модулі та екіпаж.
        Station myStation = new Station("СумДУ-Орбіта");

        // Додаємо початковий склад екіпажу.
        // Екіпаж зберігається в колекції List<String> всередині Station.
        myStation.addCrewMember("Командир Владислав");
        myStation.addCrewMember("Інженер Олексій");

        // Створюємо три різні модулі станції.
        // Всі вони мають тип Module, але фактично є об'єктами різних класів.
        // Це приклад поліморфізму.
        Module resModule = new ResidentialModule("Альфа (Житловий)");
        Module nrgModule = new EnergyModule("Гамма (Енергетичний)");
        Module sciModule = new ScientificModule("Бета (Науковий)");

        // Додаємо модулі до станції.
        // Тут проявляється агрегація: станція містить список модулів.
        myStation.addModule(resModule);
        myStation.addModule(nrgModule);
        myStation.addModule(sciModule);

        // Створюємо об'єкт внутрішнього класу Monitor.
        // Він використовується для перегляду поточного стану станції.
        Station.Monitor monitor = myStation.new Monitor();

        // Scanner використовується для читання введення користувача з консолі.
        Scanner scanner = new Scanner(System.in);

        // Змінна керує роботою головного циклу меню.
        boolean isRunning = true;

        while (isRunning) {
            // На початку кожної ітерації меню показуємо поточний стан станції.
            monitor.checkStatus();

            // Головне меню програми.
            System.out.println(ANSI_GRAY + "Оберіть дію:" + ANSI_RESET);
            System.out.println(ANSI_CYAN + "1" + ANSI_RESET + ANSI_GRAY + " - Оновити статус" + ANSI_RESET);
            System.out.println(ANSI_CYAN + "2" + ANSI_RESET + ANSI_GRAY + " - Управління модулями" + ANSI_RESET);
            System.out.println(ANSI_CYAN + "3" + ANSI_RESET + ANSI_GRAY + " - Екіпаж" + ANSI_RESET);
            System.out.println(ANSI_CYAN + "0" + ANSI_RESET + ANSI_GRAY + " - Зберегти та вийти" + ANSI_RESET);
            System.out.print(ANSI_GRAY + "Ваш вибір: " + ANSI_RESET);

            // Зчитуємо вибір користувача як рядок.
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        // Окремої дії тут не потрібно.
                        // Цей пункт просто оновлює статус, бо цикл меню знову викликає monitor.checkStatus().
                        break;

                    case "2":
                        // Перехід у підменю керування модулями.
                        manageModules(scanner, myStation, resModule, nrgModule, sciModule);
                        break;

                    case "3":
                        // Перехід у підменю керування екіпажем.
                        manageCrew(scanner, myStation);
                        break;

                    case "0":
                        // Перед виходом зберігаємо фінальний стан станції у файл.
                        // Файл використовується як локальна фіксація результату роботи програми.
                        myStation.saveStateToFile("station_status.txt");
                        isRunning = false;
                        System.out.println(ANSI_CYAN + "\nПрограму безпечно завершено. Дані збережено." + ANSI_RESET);
                        break;

                    default:
                        // Якщо користувач ввів невідому команду, програма не завершується.
                        System.out.println(ANSI_RED + "ПОМИЛКА: Невідома команда. Спробуйте ще раз." + ANSI_RESET);
                }
            } catch (StationException e) {
                // Тут обробляються власні винятки StationException.
                // Наприклад: спроба увімкнути вже увімкнені модулі або звільнити командира.
                System.out.println(ANSI_RED + "\nСИСТЕМНЕ ПОВІДОМЛЕННЯ: " + e.getMessage() + ANSI_RESET);
            }
        }

        // Закриваємо Scanner після завершення роботи програми.
        scanner.close();
    }

    // Підменю для керування модулями станції.
    // Меню динамічне: якщо модуль увімкнений, пропонується його вимкнути;
    // якщо вимкнений — пропонується увімкнути.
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
            case "1":
                // Перемикаємо стан житлового модуля.
                if (res.isWorking()) {
                    res.turnOff();
                } else {
                    res.turnOn();
                }
                break;

            case "2":
                // Перемикаємо стан енергетичного модуля.
                if (nrg.isWorking()) {
                    nrg.turnOff();
                } else {
                    nrg.turnOn();
                }
                break;

            case "3":
                // Перемикаємо стан наукового модуля.
                if (sci.isWorking()) {
                    sci.turnOff();
                } else {
                    sci.turnOn();
                }
                break;

            case "8":
                // Увімкнення всіх модулів одразу.
                turnAllOn(station);
                break;

            case "9":
                // Вимкнення всіх модулів одразу.
                turnAllOff(station);
                break;

            case "0":
                // Повернення до головного меню.
                break;

            default:
                System.out.println(ANSI_RED + "Невідома команда." + ANSI_RESET);
        }
    }

    // Метод вмикає всі модулі станції.
    // Якщо всі модулі вже увімкнені, генерується власний виняток StationException.
    private static void turnAllOn(Station station) throws StationException {
        List<Module> mods = station.getModules();

        boolean allWorking = true;

        // Перевіряємо, чи всі модулі вже працюють.
        for (Module m : mods) {
            if (!m.isWorking()) {
                allWorking = false;
            }
        }

        if (allWorking) {
            throw new StationException("Всі модулі вже увімкнені! Немає що вмикати.");
        }

        // Вмикаємо тільки ті модулі, які ще не працюють.
        for (Module m : mods) {
            if (!m.isWorking()) {
                m.turnOn();
            }
        }

        System.out.println(ANSI_GREEN + "Усі модулі успішно запущено!" + ANSI_RESET);
    }

    // Метод вимикає всі модулі станції.
    // Якщо всі модулі вже вимкнені, генерується власний виняток StationException.
    private static void turnAllOff(Station station) throws StationException {
        List<Module> mods = station.getModules();

        boolean allOff = true;

        // Перевіряємо, чи всі модулі вже вимкнені.
        for (Module m : mods) {
            if (m.isWorking()) {
                allOff = false;
            }
        }

        if (allOff) {
            throw new StationException("Всі модулі вже вимкнені! Немає що зупиняти.");
        }

        // Вимикаємо тільки ті модулі, які зараз працюють.
        for (Module m : mods) {
            if (m.isWorking()) {
                m.turnOff();
            }
        }

        System.out.println(ANSI_GREEN + "Усі модулі безпечно зупинено!" + ANSI_RESET);
    }

    // Підменю для керування екіпажем станції.
    // Дозволяє переглянути екіпаж, додати нового члена або звільнити члена екіпажу.
    private static void manageCrew(Scanner scanner, Station station) throws StationException {
        System.out.println(ANSI_GRAY + "\n--- УПРАВЛІННЯ ЕКІПАЖЕМ ---" + ANSI_RESET);
        System.out.println("Поточний склад екіпажу:");

        // Отримуємо список екіпажу зі станції та виводимо його з номерами.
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
                // Додаємо нового члена екіпажу до списку.
                System.out.print(ANSI_GRAY + "Введіть ім'я та посаду: " + ANSI_RESET);
                String name = scanner.nextLine();
                station.addCrewMember(name);
                System.out.println(ANSI_GREEN + "Новий член екіпажу успішно прибув на станцію!" + ANSI_RESET);
                break;

            case "2":
                // Звільнення члена екіпажу за номером.
                // Користувач бачить нумерацію з 1, тому від введеного числа віднімаємо 1.
                System.out.print(ANSI_GRAY + "Введіть НОМЕР члена екіпажу для звільнення: " + ANSI_RESET);

                try {
                    int indexToFire = Integer.parseInt(scanner.nextLine()) - 1;
                    station.removeCrewMember(indexToFire);
                } catch (NumberFormatException e) {
                    // Якщо користувач ввів не число, показуємо помилку.
                    System.out.println(ANSI_RED + "ПОМИЛКА: Будь ласка, введіть число." + ANSI_RESET);
                }
                break;

            case "0":
                // Повернення до головного меню.
                break;

            default:
                // Обробка невідомої команди в меню екіпажу.
                System.out.println(ANSI_RED + "ПОМИЛКА: Невідома команда в меню екіпажу. Спробуйте ще раз." + ANSI_RESET);
                break;
        }
    }
}