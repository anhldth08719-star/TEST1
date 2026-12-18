package Bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

public class XeServiceTest {
    XeService xs=new XeService();
    @BeforeEach
    void setUp() {
        xs = new XeService();
        xs.them(new Xe("XE01", "Civic", "Honda", 2024, 800f));
    }

    // Biên dưới hợp lệ: 100
    @Test
    void testSuaXe_GiaBanBienDuoi100_ThanhCong() {
        Xe capnhat = new Xe("XE01", "Civic RS", "Honda", 2025, 100f);
        assertTrue(xs.sua(capnhat));
        assertEquals(100f, xs.getDsxe().get(0).getGiaban());
    }

    // Biên trên hợp lệ: 5000
    @Test
    void testSuaXe_GiaBanBienTren5000_ThanhCong() {
        Xe capnhat = new Xe("XE01", "S-Class", "Mercedes", 2025, 5000f);
        assertTrue(xs.sua(capnhat));
        assertEquals(5000f, xs.getDsxe().get(0).getGiaban());
    }

    // Phân vùng hợp lệ giữa khoảng (100, 5000)
    @Test
    void testSuaXe_GiaBanHopLeGiuaKhoang_ThanhCong() {
        Xe capnhat = new Xe("XE01", "Camry", "Toyota", 2025, 1250.5f);
        assertTrue(xs.sua(capnhat));
        assertEquals("Camry", xs.getDsxe().get(0).getTenxe());
    }

    // Cận biên dưới không hợp lệ: 99.9f
    @Test
    void testSuaXe_GiaBanNhoHon100_NemException() {
        Xe capnhat = new Xe("XE01", "Morning", "Kia", 2022, 99.9f);
        assertThrows(IllegalArgumentException.class, () -> xs.sua(capnhat));
    }

    // Cận biên trên không hợp lệ: 5000.1f
    @Test
    void testSuaXe_GiaBanLonHon5000_NemException() {
        Xe capnhat = new Xe("XE01", "Maybach", "Mercedes", 2025, 5000.1f);
        assertThrows(IllegalArgumentException.class, () -> xs.sua(capnhat));
    }

    // Validate mã xe không tồn tại
    @Test
    void testSuaXe_MaXeKhongTonTai_NemException() {
        Xe capnhat = new Xe("XE999", "Accord", "Honda", 2024, 1200f);
        assertThrows(IllegalArgumentException.class, () -> xs.sua(capnhat));
    }

    // Validate mã xe rỗng/null
    @Test
    void testSuaXe_MaXeRong_NemException() {
        Xe capnhat = new Xe("", "Accord", "Honda", 2024, 1200f);
        assertThrows(IllegalArgumentException.class, () -> xs.sua(capnhat));
    }

    // Đối tượng truyền vào null
    @Test
    void testSuaXe_XeNull_NemException() {
        assertThrows(IllegalArgumentException.class, () -> xs.sua(null));
    }
}
