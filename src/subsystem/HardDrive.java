package subsystem;

public class HardDrive {
    private int storageSize; // in GB
    private boolean spinning = false;

    public HardDrive(int storageSize) {
        this.storageSize = storageSize;
    }

    public byte[] read(long lba, int size) {
        System.out.println("HardDrive (" + storageSize + "GB): Reading " + size +
                " bytes from sector " + lba);
        spinning = true;
        return new byte[size]; // dummy data
    }

    public void spinDown() {
        if (spinning) {
            System.out.println("HardDrive (" + storageSize + "GB): Spinning down safely...");
            spinning = false;
        } else {
            System.out.println("HardDrive is already stopped.");
        }
    }
}
