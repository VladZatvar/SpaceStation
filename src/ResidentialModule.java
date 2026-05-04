public class ResidentialModule extends AbstractModule {

    public ResidentialModule(String name) {
        super(name);
    }

    @Override
    public void turnOn() throws StationException {
        if (isWorking()) {
            throw new StationException("Помилка: Житловий модуль '" + getName() + "' вже працює!");
        }
        setWorking(true);
        System.out.println("Житловий модуль '" + getName() + "' увімкнено. Системи життєзабезпечення в нормі.");
    }

    @Override
    public void turnOff() throws StationException {
        if (!isWorking()) {
            throw new StationException("Помилка: Житловий модуль '" + getName() + "' вже вимкнено!");
        }
        setWorking(false);
        System.out.println("Житловий модуль '" + getName() + "' вимкнено. Екіпаж евакуйовано.");
    }
}