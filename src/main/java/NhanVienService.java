import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    public List<NhanVien> dsNhanVien = new ArrayList<>();
    public boolean themNhanVien(NhanVien nv){
        if(nv == null){
            throw new IllegalArgumentException("nhan vien k duoc de trong");
        }
        if(nv.getMaSV() == null || nv.getMaSV().trim().isEmpty() ||
        nv.getHoTen() == null || nv.getHoTen().trim().isEmpty() ||
        nv.getLuong() <= 0){
            throw new IllegalArgumentException("Khong duoc de trong cac truong");
        }
        if(nv.getTuoi() < 18 || nv.getTuoi() > 60){
            throw new IllegalArgumentException("Tuoi phai nam trong khoang");
        }
        return dsNhanVien.add(nv);
    }
}
