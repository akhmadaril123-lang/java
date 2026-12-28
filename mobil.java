public class mobil {
    // istansi
    private String merek;
    private String jenis;
    private String BahanBakar;
    private double CC;

    // konstruktor
    public mobil (String Mrk, String Jns) {
        merek = Mrk;
        jenis = Jns;
    }

    public void setmerek(String Mrk){merek = Mrk;}
    public void setjenis(String Jns){jenis = Jns;}
    public void setBahanBakar(String BB){BahanBakar = BB;}
    public void setCC(double cyl){CC = cyl;}
    public String getMerek(){return merek;}
    public String getJenis(){return jenis;}
    public String getbb(){return BahanBakar;}
    public double getcc(){return CC;}

}