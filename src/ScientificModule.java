public class ScientificModule extends AbstractModule {

    public ScientificModule(String name) {
        super(name);
    }

    @Override
    public void turnOn() throws StationException {
        if (isWorking()) {
            throw new StationException("Помилка: Науковий модуль '" + getName() + "' вже працює!");
        }
        setWorking(true);
        System.out.println("Науковий модуль '" + getName() + "' увімкнено. Лабораторії готові до досліджень.");
    }

    @Override
    public void turnOff() throws StationException {
        if (!isWorking()) {
            throw new StationException("Помилка: Науковий модуль '" + getName() + "' вже вимкнено!");
        }
        setWorking(false);
        System.out.println("Науковий модуль '" + getName() + "' вимкнено. Дослідження призупинено.");
    }
}