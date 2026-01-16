import java.util.ArrayList;
import java.util.Date;

public class Car {
    private Integer id;
    private String uuid;
    private String model;
    private ArrayList<Airbag> airbags;
    private Integer rok;
    private String kolor;

    private Boolean faktura;

    private String link;

    private CustomData data;

    private Integer cena;
    private Double vat;

    private ArrayList<String> photos;
    //private ArrayList<Boolean> poduszki;

    //WYSŁANIE OBJEKTÓW Z KLIENTA NIE SERWERA


    public Car(Integer id, String uuid, String model,  ArrayList<Airbag> airbags,Integer rok, String kolor, Boolean faktura, String link, CustomData data,Integer cena ,Double vat, ArrayList<String> photos) {
        this.id = id;
        this.uuid = uuid;
        this.model = model;
        this.airbags = airbags;
        this.rok = rok;
        this.kolor = kolor;
        this.faktura = faktura;
        this.link = link;
        this.data = data;
        this.cena = cena;
        this.vat = vat;
        this.photos = photos;

    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setAirbags() {
        System.out.println("TEST " + this.airbags.toString());

    }

    public String getUuid() {
        return uuid;
    }

    public String getModel() {
        return model;
    }

    public ArrayList<Airbag> getAirbags() {
        return airbags;
    }

    public Integer getRok() {
        return rok;
    }

    public String getKolor() {
        return kolor;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setRok(Integer rok) {
        this.rok = rok;
    }

    public void setFaktura(Boolean faktura) {
        this.faktura = faktura;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public CustomData getData() {
        return data;
    }

    public void setData(CustomData data) {
        this.data = data;
    }

    public Integer getCena() {
        return cena;
    }

    public void setCena(Integer cena) {
        this.cena = cena;
    }

    public Double getVat() {
        return vat;
    }

    public void setVat(Double vat) {
        this.vat = Double.valueOf(vat);
    }

    public void setPhotos(ArrayList<String> photos) {
        this.photos = photos;
    }

    public ArrayList<String> getPhotos() {
        return photos;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", uuid='" + uuid + '\'' +
                ", model='" + model + '\'' +
                ", airbags=" + airbags +
                ", rok=" + rok +
                ", kolor='" + kolor + '\'' +
                ", faktura=" + faktura +
                '}';
    }
}
