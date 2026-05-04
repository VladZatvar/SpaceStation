public abstract class AbstractModule implements Module {
    private String name;
    private boolean isWorking;

    public AbstractModule(String name) {
        this.name = name;
        this.isWorking = false; // За замовчуванням модуль вимкнений
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isWorking() {
        return isWorking;
    }

    // Спеціальний метод, щоб класи-спадкоємці могли змінювати стан роботи
    protected void setWorking(boolean working) {
        this.isWorking = working;
    }
}