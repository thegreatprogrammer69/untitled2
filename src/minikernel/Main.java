package minikernel;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Create browser
        Process browser = new Process(1, "Firefox", 2048, 25.5, false);

        // Create termital
        Process terminal = new Process();
        terminal.setPid(2);
        terminal.setName("Terminal");
        terminal.setMemoryUsage(128);
        terminal.setCpuUsage(2.0);


        System.out.println("=== MiniKernel: Kernel Simulator ===");
        System.out.print("Enter a process name: ");

        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter again: ");
            name = scanner.nextLine().trim();
        }

        int requestedMemory = readMemory(scanner);
        Process custom = new Process(3, name, requestedMemory, 10.0, false);

        Memory memory = new Memory(4096, 0, 3200);
        Process[] processes = {browser, terminal, custom};

        Computer computer = new Computer();
        computer.setName("MyComputer");
        computer.setMemory(memory);
        computer.setProcesses(processes);

        System.out.println("\nComputer: " + computer.getName());
        System.out.printf("RAM: %d MB, %d MHz%n", memory.getCapacity(), memory.getFrequency());

        // Display an object's state before and after a setter call.
        System.out.printf("Before rename: %s%n", terminal.getName());
        terminal.setName("System Terminal");
        System.out.printf("After rename:  %s%n", terminal.getName());

        System.out.println("\nStarting processes...");
        for (Process process : computer.getProcesses()) {
            boolean started = computer.startProcess(process.getPid());
            System.out.printf("%s: %s%n", process.getName(), started ? "started" : "not started");
        }

        printStatus(computer);

        System.out.println("\nStopping Firefox...");
        System.out.println(computer.stopProcess(1) ? "Stopped." : "Could not stop.");
        printStatus(computer);

        if (!custom.isRunning()) {
            System.out.println("\nRetrying the custom process...");
            System.out.println(computer.startProcess(3) ? "started" : "not started");
            printStatus(computer);
        }

        System.out.println("\nTotal process created: " + Process.getTotalProcesses());
        scanner.close();
    }

    private static int readMemory(Scanner scanner) {
        while (true) {
            System.out.print("Enter required RAM in MB: ");
            if (scanner.hasNextInt()) {
                int amount = scanner.nextInt();
                scanner.nextLine();
                if (amount > 0) {
                    return amount;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Please enter a positive integer.");
        }
    }

    private static void printStatus(Computer computer) {
        System.out.println("\n=== Process table ===");
        System.out.printf("%-5s %-20s %8s %8s %-10s %s%n",
                "PID", "Name", "RAM (MB)", "CPU (%)", "State", "Heavy");
        for (Process process : computer.getProcesses()) {
            System.out.printf("%-5d %-20s %8d %8.1f %-10s %s%n",
                    process.getPid(), process.getName(),
                    process.getMemoryUsage(), process.getCpuUsage(),
                    process.isRunning() ? "Running" : "Stopped",
                    process.isResourceIntensive() ? "Yes" : "No");
        }

        Memory memory = computer.getMemory();
        System.out.printf("RAM used: %d/%d MB (%.1f%%)%n", memory.getUsedMemory(), memory.getCapacity(), memory.getUsagePercentage());
        System.out.println("RAM available: " + memory.getAvailableMemory() + " MB");
        System.out.println("Running processes: " + computer.getRunningProcessCount());
    }
}
