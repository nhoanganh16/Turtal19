import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    private TinhTongSoLe tinhTongSoLe;
    @BeforeEach
    void setUp() {
        tinhTongSoLe = new TinhTongSoLe();
    }
    @Test
    void HL_bien1(){
        int thucTe = tinhTongSoLe.TinhTong(1,1);
        int mongMuon = 1;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    void HL_bien2(){
        int thucTe = tinhTongSoLe.TinhTong(1,2);
        int mongMuon = 1;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    void HL_bien499(){
        int thucTe = tinhTongSoLe.TinhTong(499,500);
        int mongMuon = 499;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    void HL_bien500(){
        int thucTe = tinhTongSoLe.TinhTong(500,500);
        int mongMuon = 0;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    void KHL_bienam(){
        assertThrows(IllegalArgumentException.class, () -> {tinhTongSoLe.TinhTong(-1,1);});
    }
    @Test
    void KHL_bien501(){
        assertThrows(IllegalArgumentException.class, () -> {tinhTongSoLe.TinhTong(500,501);});
    }
}