package subsystem;


public class Memory {
    private long storageSize; // in bytes or MB
    private boolean loaded = false;

    public Memory(long storageSize) {
        this.storageSize = storageSize;
    }

    public void load(long position, byte[] data) {
        loaded = true;
        System.out.println("Memory (" + storageSize + "MB): Loading data at address " + position +
                " (" + data.length + " bytes)");
    }

    public void clear() {
        if (loaded) {
            System.out.println("Memory (" + storageSize + "MB): Clearing all loaded data...");
            loaded = false;
        } else {
            System.out.println("Memory is already clear.");
        }
    }
}
