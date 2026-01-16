public class EditData {

    private String model;
    private Integer rok;

    private String uuid;

    public EditData(String model, Integer rok, String uuid) {
        this.model = model;
        this.rok = rok;
        this.uuid = uuid;
    }

    public String getModel() {
        return model;
    }

    public Integer getRok() {
        return rok;
    }

    public String getUuid() {
        return uuid;
    }
}
