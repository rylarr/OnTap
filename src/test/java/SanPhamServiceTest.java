import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService service;
    @BeforeEach
    void SetUp(){
        service = new SanPhamService();
    }
    @Test
    public void HL_bien1(){
        SanPham sp = new SanPham("SP001", "Ensure", 2000, 1000, 1,"sua");
        assertTrue(service.themSanPham(sp));
    }
    @Test
    public void HL_bien2(){
        SanPham sp = new SanPham("SP001", "Ensure", 2000, 1000, 2,"sua");
        assertTrue(service.themSanPham(sp));
    }
    @Test
    public void HL_bien199(){
        SanPham sp = new SanPham("SP001", "Ensure", 2000, 1000, 199,"sua");
        assertTrue(service.themSanPham(sp));
    }
    @Test
    public void HL_bien0(){
        SanPham sp = new SanPham("SP001", "Ensure", 2000, 1000, 0,"sua");
        assertThrows(IllegalArgumentException.class, () -> service.themSanPham(sp));
    }
    //validate da ton tai
    @Test
    public void KHL_maTonTai(){
        SanPham sp1 = new SanPham("SP001", "Ensure", 2000, 1000, 1,"sua");
        assertTrue(service.themSanPham(sp1));
        SanPham sp2 = new SanPham("SP001", "Ensure", 2000, 1000, 2,"sua");
        assertThrows(IllegalArgumentException.class, () -> service.themSanPham(sp2));
    }
}