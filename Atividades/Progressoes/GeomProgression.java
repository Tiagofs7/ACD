public class GeomProgression extends Progression {
    protected long base;

    public GeomProgression() {
        this(2);
    }
    public GeomProgression(long base) {
        super(1);
        this.base = base;
    }

    @Override
    public long nextValue() {
        current *= base;
        return current;
    }
}