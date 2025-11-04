import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RequestIteratorTest {
    private RequestAggregate aggregate;

    @BeforeEach
    void setUp() {
        aggregate = new RequestAggregate();
        aggregate.addRequest(new Request("Ленина 10", 12, LocalDateTime.now().minusMinutes(40), 3));
        aggregate.addRequest(new Request("Кирова 5", 8, LocalDateTime.now().minusMinutes(10), 1));
        aggregate.addRequest(new Request("Советская 2", 22, LocalDateTime.now().minusMinutes(30), 2));
    }

    @Test
    void testFirst() {
        RequestIterator iterator = new RequestIterator(aggregate);
        Object first = iterator.first();
        assertNotNull(first);
        assertEquals("Ленина 10", ((Request) first).getAddress());
        assertFalse(iterator.isDone());
    }

    @Test
    void testNextAndCurrentItem() {
        RequestIterator iterator = new RequestIterator(aggregate);

        Object first = iterator.first();
        assertEquals("Ленина 10", ((Request) first).getAddress());
        assertEquals(first, iterator.currentItem());

        Object second = iterator.next();
        assertEquals("Кирова 5", ((Request) second).getAddress());
        assertEquals(second, iterator.currentItem());

        Object third = iterator.next();
        assertEquals("Советская 2", ((Request) third).getAddress());
        assertEquals(third, iterator.currentItem());

        // Дальше элементов нет
        Object none = iterator.next();
        assertNull(none);
        assertTrue(iterator.isDone());
        assertNull(iterator.currentItem());
    }

    @Test
    void testIsDoneOnEmptyAggregate() {
        RequestAggregate emptyAggregate = new RequestAggregate();
        RequestIterator iterator = new RequestIterator(emptyAggregate);

        assertNull(iterator.first());
        assertTrue(iterator.isDone());
        assertNull(iterator.next());
        assertNull(iterator.currentItem());
    }

    @Test
    void testIterateAllItems() {
        RequestIterator iterator = new RequestIterator(aggregate);
        List<String> addresses = new ArrayList<>();

        for (Object request = iterator.first(); !iterator.isDone(); request = iterator.next()) {
            addresses.add(((Request) request).getAddress());
        }

        assertEquals(List.of("Ленина 10", "Кирова 5", "Советская 2"), addresses);
    }
}