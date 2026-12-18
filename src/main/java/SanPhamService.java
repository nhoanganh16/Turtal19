import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> listSP = new ArrayList<>();

    private void validate(SanPham sp){
        if(sp == null){
            throw new IllegalArgumentException("Khong duoc bo trong san pham");
        }
        if(sp.getMa() == null || sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong ma san pham");
        }
        if(sp.getSoLuong() < 1 ||  sp.getSoLuong() > 200 ){
            throw new IllegalArgumentException("So luong phai tu 1 -> 200");
        }
    }
    public boolean addSanPham(SanPham sp){
        validate(sp);
        for(SanPham sps : listSP){
            if(sps.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Ma san pham da ton tai");
            }
        }
        listSP.add(sp);
        return true;
    }
}
