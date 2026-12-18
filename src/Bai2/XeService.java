package Bai2;

import java.util.ArrayList;

public class XeService {
    public ArrayList<Xe>dsxe=new ArrayList<>();
    public ArrayList<Xe>getDsxe(){
        return dsxe;
    }
    public void them(Xe xe){
        if(xe==null||xe.getMaxe()==null||xe.getMaxe().isBlank()){
            throw new IllegalArgumentException("Mã xe ko hợp le");
        }
        dsxe.add(xe);
    }
    public boolean sua(Xe xemoi){
        if(xemoi==null||xemoi.getMaxe()==null||xemoi.getMaxe().isBlank()){
            throw new IllegalArgumentException("Mã xe ko đc để trống");
        }
        if(xemoi.getGiaban()<100f||xemoi.getGiaban()>5000f){
            throw new IllegalArgumentException("Giá bán phải từ 100 đến 5000");
        }
        for(int i=0;i<dsxe.size();i++){
            Xe hientai=dsxe.get(i);
            if(hientai.getMaxe().equals(xemoi.getMaxe())){
                dsxe.set(i,xemoi);
                return true;
            }
        }
        throw new IllegalArgumentException("Ko tìm thấy xe có mã:"+xemoi.getMaxe());
    }
}
