import java.time.LocalDateTime;

public class Client {
    public static void main(String[] args) {
        RequestAggregate aggregate = new RequestAggregate();

        aggregate.addRequest(new Request("Ленина 10", 12, LocalDateTime.now(), 3));
        aggregate.addRequest(new Request("Кирова 5", 8, LocalDateTime.now(), 1));  // самая срочная
        aggregate.addRequest(new Request("Советская 2", 22, LocalDateTime.now(), 4));
        aggregate.addRequest(new Request("Мира 15", 44, LocalDateTime.now(), 2));
        aggregate.addRequest(new Request("Трудовая 6", 9, LocalDateTime.now(), 5));


        UrgencyIterator urg = new UrgencyIterator(aggregate);
        Request mostUrgent = (Request) urg.first();
        System.out.println("Обслуживаем по срочности: " + mostUrgent);


        int index = aggregate.getAll().indexOf(mostUrgent);
        aggregate.removeAt(index);

        System.out.println("Оставшиеся заявки по очереди:");
        Iterator it = aggregate.createIterator();

        for (Object r = it.first(); !it.isDone(); r = it.next()) {
            System.out.println(r);
        }
    }
}
