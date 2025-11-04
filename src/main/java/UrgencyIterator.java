import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class UrgencyIterator extends Iterator {
    private List<Request> sorted;
    private int current = 0;

    public UrgencyIterator(RequestAggregate aggregate) {
        sorted = new ArrayList<>(aggregate.getAll());
        sorted.sort(Comparator.comparingInt(Request::getUrgency));
    }

    @Override
    public Object first() {
        current = 0;
        return sorted.size() > 0 ? sorted.get(0) : null;
    }


    @Override
    public Object next() {
        current++;
        return  !isDone() ? sorted.get(current) : null;
    }

    @Override
    public boolean isDone() {
        return current >= sorted.size();
    }

    @Override
    public Object currentItem() {
        return !isDone() ? sorted.get(current) : null;
    }
}

