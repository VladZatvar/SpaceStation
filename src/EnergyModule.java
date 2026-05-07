// Клас EnergyModule описує енергетичний модуль космічної станції.
// Він наслідується від AbstractModule і відповідає за імітацію роботи енергетичного блоку.
public class EnergyModule extends AbstractModule {

    // Конструктор передає назву модуля в конструктор батьківського класу AbstractModule.
    public EnergyModule(String name) {
        super(name);
    }

    // Вмикає енергетичний модуль.
    // Якщо модуль уже працює, генерується власний виняток StationException.
    @Override
    public void turnOn() throws StationException {
        if (isWorking()) {
            throw new StationException("Помилка: Енергетичний модуль '" + getName() + "' вже генерує енергію!");
        }

        // Якщо модуль був вимкнений, переводимо його в стан "працює".
        setWorking(true);
        System.out.println("Енергетичний модуль '" + getName() + "' увімкнено. Реактор запущено.");
    }

    // Вимикає енергетичний модуль.
    // Якщо модуль уже вимкнений, генерується власний виняток StationException.
    @Override
    public void turnOff() throws StationException {
        if (!isWorking()) {
            throw new StationException("Помилка: Енергетичний модуль '" + getName() + "' вже вимкнено!");
        }

        // Якщо модуль працював, переводимо його в стан "вимкнено".
        setWorking(false);
        System.out.println("Енергетичний модуль '" + getName() + "' вимкнено. Реактор зупинено.");
    }
}