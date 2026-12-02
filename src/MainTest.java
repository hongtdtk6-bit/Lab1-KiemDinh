import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    void testTinhTongSoChan() {
        assertEquals(30, Main.tinhTongSoChan(10));
    }
}
