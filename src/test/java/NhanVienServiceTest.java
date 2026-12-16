import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    private NhanVienService nhanVienService;
    @BeforeEach
    void setUp(){
        nhanVienService = new NhanVienService();
    }
    @Test
    public void HL_bien18(){
        NhanVien nv = new NhanVien("bh078","Phu",18,90000000,"Dieu hanh");
        assertTrue(nhanVienService.themNhanVien(nv));
    }
    @Test
    public void HL_bien60(){
        NhanVien nv = new NhanVien("bh077","Pu",60,90000000,"Dieu hanh");
        assertTrue(nhanVienService.themNhanVien(nv));
    }
}