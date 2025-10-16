package app;

import facade.ComputerFacade;
import subsystem.CPU;
import subsystem.HardDrive;
import subsystem.Memory;

public class Main {
    public static void main(String[] args) {
        CPU cpu = new CPU("Inter Core I5");
        Memory memory = new Memory(32);
        HardDrive hardDrive = new HardDrive(2048);

        ComputerFacade computer = new ComputerFacade(cpu,memory,hardDrive);
        computer.start();
        System.out.println("-----------------------");
        computer.shutdown();
    }
}
