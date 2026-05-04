public class EnergyModule extends AbstractModule {

    public EnergyModule(String name) {
        super(name);
    }

    @Override
    public void turnOn() throws StationException {
        if (isWorking()) {
            throw new StationException("Помилка: Енергетичний модуль '" + getName() + "' вже генерує енергію!");
        }
        setWorking(true);
        System.out.println("Енергетичний модуль '" + getName() + "' увімкнено. Реактор запущено.");
    }

    @Override
    public void turnOff() throws StationException {
        if (!isWorking()) {
            throw new StationException("Помилка: Енергетичний модуль '" + getName() + "' вже вимкнено!");
        }
        setWorking(false);
        System.out.println("Енергетичний модуль '" + getName() + "' вимкнено. Реактор зупинено.");
    }
}