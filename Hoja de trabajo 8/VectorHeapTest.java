import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VectorHeapTest {

    private VectorHeap<Paciente> heap;

    @BeforeEach
    void setUp() {
        heap = new VectorHeap<>();
        heap.add(new Paciente("Juan", "fractura", 'C'));
        heap.add(new Paciente("Maria", "apendicitis", 'A'));
        heap.add(new Paciente("Luis", "gripe", 'D'));
    }

    @Test
    void testAddAndRemoveOrder() {
        // Debe salir primero el de mayor prioridad (A)
        Paciente p1 = heap.remove();
        assertEquals('A', p1.prioridad);

        Paciente p2 = heap.remove();
        assertEquals('C', p2.prioridad);

        Paciente p3 = heap.remove();
        assertEquals('D', p3.prioridad);
    }

    @Test
    void testIsEmpty() {
        heap.remove();
        heap.remove();
        heap.remove();
        assertTrue(heap.isEmpty());
    }

    @Test
    void testRemoveOnEmpty() {
        heap = new VectorHeap<>();
        assertNull(heap.remove());
    }
}

