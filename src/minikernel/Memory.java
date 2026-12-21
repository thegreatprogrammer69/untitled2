package minikernel;

public class Memory {
    private int capacity;
    private int usedMemory;
    private int frequency;

    public Memory() {

        this(8192, 0, 3200);
    }

    public Memory(int capacity, int usedMemory, int frequency) {
        setCapacity(capacity);
        setUsedMemory(usedMemory);
        setFrequency(frequency);
    }

    public int getCapacity() {
        return capacity; }

    public void setCapacity(int capacity) {
        if (capacity <= 0 || capacity < usedMemory) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
    }

    public int getUsedMemory() {
        return usedMemory; }

    public void setUsedMemory(int usedMemory) {
        if (usedMemory < 0 || usedMemory > capacity) {
            throw new IllegalArgumentException("Used memory must be within capacity.");
        }
        this.usedMemory = usedMemory;
    }

    public int getFrequency() { return frequency; }

    public void setFrequency(int frequency) {
        if (frequency <= 0) {
            throw new IllegalArgumentException("Memory frequency must be positive.");
        }
        this.frequency = frequency;
    }

    public int getAvailableMemory() {

        return capacity - usedMemory;
    }

    public double getUsagePercentage() {

        return 100.0 * usedMemory / capacity;
    }

    public boolean allocate(int amount) {
        if (amount <= 0 || amount > getAvailableMemory()) {
            return false;
        }
        usedMemory += amount;
        return true;
    }

    public boolean release(int amount) {
        if (amount <= 0 || amount > usedMemory) {
            return false;
        }
        usedMemory -= amount;
        return true;
    }
}
