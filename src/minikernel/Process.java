package minikernel;

public class Process {
    private int pid;
    private String name;
    private int memoryUsage;
    private double cpuUsage;
    private boolean running;

    private static int totalProcesses = 0;

    public Process() {

        this(1, "Untitled", 64, 0.0, false);
    }

    public Process(int pid, String name, int memoryUsage, double cpuUsage, boolean running) {
        setPid(pid);
        setName(name);
        setMemoryUsage(memoryUsage);
        setCpuUsage(cpuUsage);
        this.running = running;
        totalProcesses++;
    }

    public int getPid() { return pid; }

    public void setPid(int pid) {
        if (pid <= 0 || running) {
            throw new IllegalArgumentException("PID must be positive and process stopped.");
        }
        this.pid = pid;
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Process name cannot be empty.");
        }
        this.name = name;
    }

    public int getMemoryUsage() {
        return memoryUsage; }

    public void setMemoryUsage(int memoryUsage) {
        if (memoryUsage <= 0 || running) {
            throw new IllegalArgumentException("Memory must be positive and process stopped.");
        }
        this.memoryUsage = memoryUsage;
    }

    public double getCpuUsage() { return cpuUsage; }

    public void setCpuUsage(double cpuUsage) {
        if (!Double.isFinite(cpuUsage) || cpuUsage < 0 || cpuUsage > 100) {
            throw new IllegalArgumentException("CPU usage must be between 0 and 100.");
        }
        this.cpuUsage = cpuUsage;
    }

    public boolean isRunning() {
        return running; }

    public void setRunning(boolean running) {

        this.running = running;
    }

    public void start() {

        setRunning(true);
    }

    public void terminate() {

        setRunning(false);
    }

    public boolean isResourceIntensive() {

        return memoryUsage >= 1024 || cpuUsage >= 50.0;
    }

    public static int getTotalProcesses() {
        return totalProcesses;
    }
}
