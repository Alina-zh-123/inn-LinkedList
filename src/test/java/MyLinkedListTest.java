import com.zhilyuk.user.entity.MyLinkedList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyLinkedListTest {
    @Test
    void isEmpty_shouldReturnTrue() {
        MyLinkedList<String> list = new MyLinkedList<>();
        assertTrue(list.isEmpty());
    }

    @Test
    void isEmpty_shouldReturnFalse() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addFirst("Hello");
        assertFalse(list.isEmpty());
    }

    @Test
    void size_shouldReturnZeroWhenListIsEmpty() {
        MyLinkedList<String> list = new MyLinkedList<>();
        assertEquals(0, list.size());
    }

    @Test
    void get_shouldThrowExceptionForInvalidIndex() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(4));
    }
}