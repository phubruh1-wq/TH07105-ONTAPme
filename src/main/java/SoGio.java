public class SoGio {
    public String tinhPhiGuiXe(int so){
        if(so <= 0 || so > 24){
            throw new IllegalArgumentException("So chi duoc nam trong khoang 0 den 24");
        }
        if(so <= 2){
            return "5000";
        }else if(so <= 8){
            return "10000";
        }else{
            return "20000";
        }
    }
}
