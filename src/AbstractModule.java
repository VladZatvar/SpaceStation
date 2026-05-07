// Абстрактний клас AbstractModule є базовим класом для всіх модулів станції.
// Він реалізує інтерфейс Module і містить спільні поля та методи,
// які потрібні житловому, енергетичному і науковому модулям.
public abstract class AbstractModule implements Module {

    // Назва модуля.
    // Поле private використовується для інкапсуляції.
    private String name;

    // Поточний стан модуля:
    // true — модуль працює, false — модуль вимкнений.
    private boolean isWorking;

    // Конструктор приймає назву модуля.
    // За замовчуванням новий модуль створюється вимкненим.
    public AbstractModule(String name) {
        this.name = name;
        this.isWorking = false;
    }

    // Повертає назву модуля.
    @Override
    public String getName() {
        return name;
    }

    // Повертає поточний стан модуля.
    @Override
    public boolean isWorking() {
        return isWorking;
    }

    // Захищений метод для зміни стану модуля.
    // Він protected, бо ним повинні користуватися тільки класи-спадкоємці:
    // ResidentialModule, EnergyModule, ScientificModule.
    protected void setWorking(boolean working) {
        this.isWorking = working;
    }
}