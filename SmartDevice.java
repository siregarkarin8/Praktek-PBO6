// Abstract class sebagai blueprint perangkat pintar
public abstract class SmartDevice {
    protected String ipAddress;

    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Kontrak wajib: setiap SmartDevice harus bisa dinyalakan
    public abstract void turnOn();
}