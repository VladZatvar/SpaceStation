// Клас ResidentialModule описує житловий модуль космічної станції.
// Він наслідується від AbstractModule і реалізує власну логіку вмикання та вимикання.
public class ResidentialModule extends AbstractModule {

    // Конструктор передає назву модуля в конструктор батьківського класу AbstractModule.
    public ResidentialModule(String name) {
        super(name);
    }

    // Вмикає житловий модуль.
    // Якщо модуль уже працює, генерується власний виняток StationException.
    @Override
    public void turnOn() throws StationException {
        if (isWorking()) {
            throw new StationException("Помилка: Житловий модуль '" + getName() + "' вже працює!");
        }

        // Якщо модуль був вимкнений, змінюємо його стан на працюючий.
        setWorking(true);
        System.out.println("Житловий модуль '" + getName() + "' увімкнено. Системи життєзабезпечення в нормі.");
    }

    // Вимикає житловий модуль.
    // Якщо модуль уже вимкнений, генерується власний виняток StationException.
    @Override
    public void turnOff() throws StationException {
        if (!isWorking()) {
            throw new StationException("Помилка: Житловий модуль '" + getName() + "' вже вимкнено!");
        }

        // Якщо модуль працював, змінюємо його стан на вимкнений.
        setWorking(false);
        System.out.println("Житловий модуль '" + getName() + "' вимкнено. Екіпаж евакуйовано.");
    }
}