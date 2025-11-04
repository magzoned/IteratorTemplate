public abstract class Aggregate {
    public  abstract Iterator  createIterator();

    public abstract int getCount();

    public abstract Object getItem(int index);

}
