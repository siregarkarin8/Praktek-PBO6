public class MainHub {
    public static void main(String[] args) {
        // Upcasting: SmartLamp disimpan dalam wadah SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.10");

        // Dynamic Dispatch: method turnOn() dipanggil sesuai objek sebenarnya
        device.turnOn();

        // Downcasting: mengubah referensi SmartDevice menjadi Connectable
        // agar bisa memanggil connectWifi()
        Connectable lamp = (Connectable) device;
        lamp.connectWifi();
    }
}