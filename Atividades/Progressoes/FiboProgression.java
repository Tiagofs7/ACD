public class FiboProgression extends Progression(){
    protected long prev;

    public FiboProgression(){
    this(0, 1);
}

public FiboProgression(long first, long second){
    super(first);
    
    this.prev = first - second;
}

@Override 
public long nextValue(){
    long temp = prev;
    prev = current;
    current = current + temp;
    return current;
 }
}