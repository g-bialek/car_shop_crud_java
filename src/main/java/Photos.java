import java.util.ArrayList;

public class Photos {

    private ArrayList<String> data;
    private String uuid;

    public Photos(ArrayList<String> data, String uuid) {
        this.data = data;
        this.uuid = uuid;
    }

    public ArrayList<String> getData() {
        return data;
    }

    public void setData(ArrayList<String> data) {
        this.data = data;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}
