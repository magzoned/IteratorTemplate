public  class RequestIterator extends  Iterator {
    private RequestAggregate aggregate;
    private int current = 0;

    public RequestIterator(RequestAggregate aggregate) {
        this.aggregate = aggregate;
    }

    @Override
    public Object first() {
        current = 0;
        return aggregate.getCount() > 0 ? aggregate.getItem(0) : null;
    }

    @Override
    public Object next() {
        current++;
        return !isDone() ? aggregate.getItem(current) : null;

    }

    @Override
    public boolean isDone() {
        return current >= aggregate.getCount();
    }

    @Override
    public Object currentItem() {
        return !isDone() ? aggregate.getItem(current) : null;
    }

}
