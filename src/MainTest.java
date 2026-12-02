import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    // Đường đi 1: Không vào vòng lặp
    @Test
    void testKhongVaoVongLap() {
        assertEquals(0, Main.tinhTongSoChan(0));
    }

    // Đường đi 2: Vào vòng lặp, if sai
    @Test
    void testIfSai() {
        assertEquals(0, Main.tinhTongSoChan(1));
    }

    // Đường đi 3: if đúng
    @Test
    void testIfDung() {
        assertEquals(2, Main.tinhTongSoChan(2));
    }

    // Đường đi 4: Nhiều lần lặp, gồm cả if đúng và if sai
    @Test
    void testNhieuLanLap() {
        assertEquals(30, Main.tinhTongSoChan(10));
    }
}
