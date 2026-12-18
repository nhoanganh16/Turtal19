import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sanPhamService;
    @BeforeEach
    void setUp() {
        sanPhamService = new SanPhamService();
    }
    @Test
    void addSP_HL_SoLuong_1(){
        SanPham sanPham = new SanPham("SP1", "iPhone 17", 2027, 20000f, 1, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_2(){
        SanPham sanPham = new SanPham("SP2", "iPhone 17", 2027, 20000f, 2, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_199(){
        SanPham sanPham = new SanPham("SP3", "iPhone 17", 2027, 20000f, 199, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_200(){
        SanPham sanPham = new SanPham("SP4", "iPhone 17", 2027, 20000f, 200, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham));
    }
    @Test
    void addSP_KHL_SoLuong_0(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSanPham(new SanPham("SP5", "iPhone 17", 2027, 20000f, 0, "Dien Tu")));
    }
    @Test
    void addSP_KHL_SoLuong_201(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSanPham(new SanPham("SP6", "iPhone 17", 2027, 20000f, 201, "Dien Tu")));
    }
    @Test
    void addSP_KHL_Ma_Trong(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSanPham(new SanPham("", "iPhone 17", 2027, 20000f, 200, "Dien Tu")));
    }
    @Test
    void addSP_KHL_Ma_Da_Ton_Tai(){
        SanPham sanPham1 = new SanPham("SP7", "iPhone 17", 2027, 20000f, 200, "Dien Tu");
        assertTrue(sanPhamService.addSanPham(sanPham1));
        SanPham sanPham2 = new SanPham("SP7", "iPhone 17", 2027, 20000f, 200, "Dien Tu");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSanPham(sanPham2));

    }




}