package minikernel;

public class Computer {
    private String name;
    private Memory memory;
    private Process[] processes;

    public Computer() {

        this("MiniKernel", new Memory(), new Process[0]);
    }

    public Computer(String name, Memory memory, Process[] processes) {
        setName(name);
        setMemory(memory);
        setProcesses(processes);
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Computer name cannot be empty.");
        }
        this.name = name;
    }

    public Memory getMemory() { return memory; }

    public void setMemory(Memory memory) {
        if (memory == null || getRunningProcessCount() != 0) {
            throw new IllegalArgumentException("Cannot replace memory while processes are running.");
        }
        this.memory = memory;
    }

    public Process[] getProcesses() { return processes.clone(); }

    public void setProcesses(Process[] processes) {
        if (processes == null || getRunningProcessCount() != 0) {
            throw new IllegalArgumentException("Cannot replace the process table while processes are running.");
        }

        for (int i = 0; i < processes.length; i++) {
            if (processes[i] == null || processes[i].isRunning()) {
                throw new IllegalArgumentException("Only stopped processes can be registered.");
            }
            for (int j = 0; j < i; j++) {
                if (processes[i].getPid() == processes[j].getPid()) {
                    throw new IllegalArgumentException("Duplicate PID.");
                }
            }
        }

        this.processes = processes.clone();
    }

    private Process findProcess(int pid) {
        for (Process process : processes) {
            if (process.getPid() == pid) {
                return process;
            }
        }
        return null;
    }

    public boolean startProcess(int pid) {
        Process process = findProcess(pid);
        if (process == null || process.isRunning()) {
            return false;
        }
        if (!memory.allocate(process.getMemoryUsage())) {
            return false;
        }
        process.start();
        return true;
    }

    public boolean stopProcess(int pid) {
        Process process = findProcess(pid);
        if (process == null || !process.isRunning()) {
            return false;
        }
        if (!memory.release(process.getMemoryUsage())) {
            return false;
        }
        process.terminate();
        return true;
    }

    public int getRunningProcessCount() {
        int count = 0;
        if (processes != null) {
            for (Process process : processes) {
                if (process.isRunning()) {
                    count++;
                }
            }
        }
        return count;
    }
}
