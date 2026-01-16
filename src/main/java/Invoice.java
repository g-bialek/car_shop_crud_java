import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Invoice {

    private long time;
    private String title;
    private String seller;
    private String buyer;
    private ArrayList<Car> list;

    public Invoice(long time, String title, String seller, String buyer, ArrayList<Car> list) {
        this.time = time;
        this.title = title;
        this.seller = seller;
        this.buyer = buyer;
        this.list = list;
    }

    public long getTime() {
        return time;
    }

    public void setTime(Integer time) {
        this.time = time;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public String getBuyer() {
        return buyer;
    }

    public void setBuyer(String buyer) {
        this.buyer = buyer;
    }

    public ArrayList<Car> getList() {
        return list;
    }

    public void setList(ArrayList<Car> list) {
        this.list = list;
    }

    public void generateTitle(){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/mm/dd/HH/mm/ss");
        LocalDateTime now = LocalDateTime.now();
        setTitle("VAT/" + dtf.format(now));
    }

    public Integer countCost(ArrayList<Car> cars){
        Integer totalCost = 0;

        for(int i=0; i<cars.size();i++){
           totalCost += cars.get(i).getCena();
        }

        return totalCost;
    }

    public Double countVatCost(Integer cena, Double vat){
        Double pom = cena + cena * vat;
        pom *= 100;
        pom = Double.valueOf(Math.round(pom));
        pom /= 100;
        return pom;
    }
}
