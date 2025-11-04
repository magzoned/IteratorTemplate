import java.util.ArrayList;
import java.util.List;

public class RequestAggregate extends  Aggregate{

    private List<Request> requests = new ArrayList<>();


    public void addRequest(Request request) {
        requests.add(request);
    }

    public void removeAt(int index) {
        requests.remove(index);
    }
    @Override
    public Iterator createIterator() {
        return new RequestIterator(this);
    }

    @Override
    public int getCount() {
        return requests.size();
    }

    @Override
    public Object getItem(int index) {
        return requests.get(index);
    }

    public List<Request> getAll() {
        return requests;
    }
}
