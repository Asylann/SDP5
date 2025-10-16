package subsystem;

public class CPU {
    private String name;

    public CPU(String name) {
        this.name = name;
    }

    public void freeze() {
        System.out.println(name + ": Freezing processor state...");
    }

    public void jump(long position) {
        System.out.println(name + ": Jumping to memory address " + position);
    }

    public void execute() {
        System.out.println(name + ": Executing instructions...");
    }

    public void shutdown() {
        System.out.println(name + ": Powering off...");
    }
}

