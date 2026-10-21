public abstract class Progression {
    protected long current;

    public Progression() {
        this(0);
    }

    public Progression(long value) {
        current = value;
    }

    public abstract long nextValue();

    public void printProgression(int n) {
        System.out.print(current);
        for (int i = 1; i < n; i++) {
            System.out.print(" " + nextValue());
        }
        System.out.println();
    }
}
