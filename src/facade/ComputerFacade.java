package facade;

import subsystem.CPU;
import subsystem.HardDrive;
import subsystem.Memory;

public class ComputerFacade {
    private final long address = 4096;
    private final long sector  = 0x200;
    private final int  sector_size  = 512;

    private final CPU cpu;
    private final Memory memory;
    private final HardDrive hardDrive;

    public ComputerFacade(CPU cpu,Memory memory, HardDrive hardDrive) {
        this.cpu = cpu;
        this.memory = memory;
        this.hardDrive = hardDrive;
    }

    public void start() {
        byte[] bootData = hardDrive.read(sector, sector_size);
        memory.load(address, bootData);
        cpu.jump(address);
        cpu.execute();
    }

    public void shutdown() {
        System.out.println("ComputerFacade: shutdown — releasing resources and powering down");
        // 1. Make sure CPU is not executing new instructions
        cpu.freeze();
        // 2. Clear memory for security and to release resources
        memory.clear();
        // 3. Safely spin down or close the hard drive
        hardDrive.spinDown();
        // 4. Let the CPU perform its own shutdown/cleanup
        cpu.shutdown();
        System.out.println("ComputerFacade: powered down");
    }
}
