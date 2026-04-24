public class MainHub {
    public static void main(String[] args) {
        // 1. Instansiasi & Upcasting
        // Objek SmartLamp disimpan dalam wadah SmartDevice
        SmartDevice myDevice = new SmartLamp("192.168.1.10");

        // 2. Panggil method turnOn()
        // Ini bisa dipanggil karena turnOn() ada di class SmartDevice
        myDevice.turnOn();

        // 3. Downcasting
        // Wadah SmartDevice tidak punya tombol connectWifi. 
        // Kita harus mengubah tipe wadahnya kembali menjadi SmartLamp/Connectable.
        
        // SYARAT MUTLAK: Proses Downcasting
        if (myDevice instanceof SmartLamp) {
            SmartLamp lamp = (SmartLamp) myDevice; 
            lamp.connectWifi();
        }
    }
}