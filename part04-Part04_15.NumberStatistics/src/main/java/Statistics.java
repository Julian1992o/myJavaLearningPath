public class Statistics {
    private int count;
    private int sum;

    public Statistics() {
        // Initialisiere count und sum
        this.count = 0;
        this.sum = 0;
    }

    public void addNumber(int number) {
        // Erhöhe Zähler und addiere zur Summe
        this.count++;
        this.sum += number;
    }

    public int getCount() {
        return this.count;
    }

    public int sum() {
        return this.sum;
    }

    public double average() {
        // Vermeide Division durch 0
        if (this.count == 0) {
            return 0;
        }
        return 1.0 * this.sum / this.count;
    }
}