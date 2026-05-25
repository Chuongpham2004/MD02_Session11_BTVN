package B4;

public class Main {
    public static Device[] devices = new Device[3];
    public static void main(String[] args) {
        devices[0] = new SmartPhone(1, "iPhone");
        devices[1] = new Laptop(2, "MacBook");
        devices[2] = new Television(3, "iPad");

        for(Device device : devices) {
            device.turnOn();
            if (device instanceof Connectable) {
                ((Connectable) device).connectWifi();
            }
            if (device instanceof Chargeable) {
                ((Chargeable) device).charge();
            }
            device.turnOff();
            System.out.println();
        }
    }
}
