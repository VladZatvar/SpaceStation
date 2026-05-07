// Клас ScientificModule описує науковий модуль космічної станції.
// Він наслідується від AbstractModule і відповідає за імітацію роботи лабораторного блоку.
public class ScientificModule extends AbstractModule {

    // Конструктор передає назву модуля в конструктор батьківського класу AbstractModule.
    public ScientificModule(String name) {
        super(name);
    }

    // Вмикає науковий модуль.
    // Якщо модуль уже працює, генерується власний виняток StationException.
    @Override
    public void turnOn() throws StationException {
        if (isWorking()) {
            throw new StationException("Помилка: Науковий модуль '" + getName() + "' вже працює!");
        }

        // Якщо модуль був вимкнений, переводимо його в стан "працює".
        setWorking(true);
        System.out.println("Науковий модуль '" + getName() + "' увімкнено. Лабораторії готові до досліджень.");
    }

    // Вимикає науковий модуль.
    // Якщо модуль уже вимкнений, генерується власний виняток StationException.
    @Override
    public void turnOff() throws StationException {
        if (!isWorking()) {
            throw new StationException("Помилка: Науковий модуль '" + getName() + "' вже вимкнено!");
        }

        // Якщо модуль працював, переводимо його в стан "вимкнено".
        setWorking(false);
        System.out.println("Науковий модуль '" + getName() + "' вимкнено. Дослідження призупинено.");
    }
}