public class ArithProgression extends Progression {
    protected long increment;

    public ArithProgression() {
        this(1);
    }

    public ArithProgression(long increment) {
        super(); 
        this.increment = increment;
    }

    @Override
    public long nextValue() {
        current += increment;
        return current;
    }
}
