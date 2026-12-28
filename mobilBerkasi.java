public class mobilBerkasi {
    public static void main(String[]args){
        mobil mbl = new mobil("Mercedes Benz","Sport");
        mbl.setBahanBakar("Bensin");
        mbl.setCC(15000.00);
        // dapatkan informasi dari mobil
        System.out.println("merek: "+mbl.getMerek());
        System.out.println("Jenis:"+mbl.getJenis());
        System.out.println("BahanBakar:"+mbl.getcc());
        System.out.println("Cylinder:"+mbl.getcc());
    
    }
}
