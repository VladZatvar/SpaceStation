public interface Module {
    String getName();
    void turnOn() throws StationException;
    void turnOff() throws StationException;
    boolean isWorking();
}