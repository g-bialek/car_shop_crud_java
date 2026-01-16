public class Airbag {
    private String discription;
    private Boolean value;

    public Airbag(String discription, Boolean value) {
        this.discription = discription;
        this.value = value;
    }

    public String getDiscription() {
        return discription;
    }

    public Boolean getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "{" +
                "'discription':'" + discription + "\'" +
                ", 'value':'" + value + "\'" +
                '}';
    }
}
