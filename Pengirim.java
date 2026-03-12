package jasakirimkita;
public class Pengirim {
    private String idPengirim;
    private String nama;
    
    public Pengirim (String idPengirim, String nama){
        this.idPengirim = idPengirim;
        this.nama = nama;
    }
    
    public String getIdPengirim(){return idPengirim;}
    public String getnama(){return nama;}
}
