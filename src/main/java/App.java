import static spark.Spark.*;

import com.fasterxml.uuid.Generators;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.itextpdf.text.*;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.PdfWriter;
import spark.Request;
import spark.Response;

import javax.servlet.MultipartConfigElement;
import javax.servlet.ServletException;
import javax.servlet.http.Part;
import java.io.*;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.util.stream.Stream;

public class App {

    static Integer allIds = 1;
    static ArrayList<Car> cars = new ArrayList<>();

    static  Integer genIds = 1;
    static ArrayList<Car> genCars = new ArrayList<>();

    static ArrayList<String> allCarsInv = new ArrayList<>();

    static ArrayList<String> byYearInv = new ArrayList<>();

    static ArrayList<String> byPriceInv = new ArrayList<>();

    public static void main(String[] args) {
        staticFiles.location("/public");

        post("/add", (req,res) -> addFn(req,res));
        post("/getCars", (req,res) -> getFn(req,res));
        post("/delete", (req,res) -> delFn(req,res));
        post("/update", (req,res) -> editFn(req,res));
        post("/generate", (req,res) -> genFn(req,res));
        post("/getAll", (req,res) -> getGen(req,res));
        post("/invoice", (req,res) -> genFaktura(req,res));
        get("/invoice", (req,res) -> getFaktura(req,res));
        post("/invAllCars", (req,res) -> genFakturaAllCars(req,res));
        post("/invByYear", (req,res) -> genFakturaByYear(req,res));
        post("/invByPrice", (req,res) -> genFakturaByPrice(req,res));
        post("/allCarsInv", (req,res) -> getFakturyAll(req,res));
        post("/yearCarsInv", (req,res) -> getFakturyYear(req,res));
        post("/priceCarsInv", (req,res) -> getFakturyPrice(req,res));
        get("/getAllCarsInv", (req,res) -> getAllInv(req,res));
        get("/getByYearInv", (req,res) -> getByYearInv(req,res));
        get("/getByPriceInv", (req,res) -> getByPriceInv(req,res));
        post("/upload", (req,res) -> uploadImagesToCar(req,res));
        get("/thumb", (req,res) -> sendImgBack(req,res));
        post("/save", (req,res) -> saveImagesToCar(req,res));
        post("/getPhotos", (req, res) -> getPhotosToGallery(req,res));
        get("/thumbSmall", (req,res) -> sendSmallImgBack(req,res));
    }



    static String addFn(Request req, Response res) {

        ArrayList<Car> carPom = new ArrayList<>();

        System.out.println(req.body());
        Gson gson = new Gson();


        Car carNow = gson.fromJson(req.body(), Car.class);
        carNow.setId(allIds);
        allIds += 1;

        UUID uuid = Generators.randomBasedGenerator().generate();
        carNow.setUuid(String.valueOf(uuid));

        //System.out.println(req.queryParams());
//        ArrayList<Boolean> poduszki = req.queryParams("poduszki");
        carNow.setAirbags();

        System.out.println(carNow.toString());

        carPom.add(carNow);
        cars.add(carNow);

        res.type("application/json");
        Type listType = new TypeToken<ArrayList<Car>>() {}.getType();

        System.out.println(cars.toString());

        return gson.toJson(carPom, listType );

        //return carNow.toString();

    }

    static String getFn(Request req, Response res) {
        Gson gson = new Gson();
        res.type("application/json");
        Type listType = new TypeToken<ArrayList<Car>>() {}.getType();
        return gson.toJson(cars, listType );
    }

    static String delFn(Request req, Response res){
        System.out.println(req.body());
        System.out.println(req.body());

        Gson gson = new Gson();

        Uuid uuidNow = gson.fromJson(req.body(), Uuid.class);

        System.out.println(uuidNow.getUuid());

        String uuid = uuidNow.getUuid();

        for (int i=0;i<cars.size(); i++){
            if(uuid.equals(cars.get(i).getUuid())){
                cars.remove(i);
                break;
            }
        }

        return "a";
    }

    static String editFn(Request req, Response res){
        System.out.println(req.body());
        Gson gson = new Gson();

        EditData data = gson.fromJson(req.body(), EditData.class);

        System.out.println(data.getModel());
        System.out.println(data.getRok());
        System.out.println(data.getUuid());

        String uuid = data.getUuid();
        String model = data.getModel();
        Integer rok = data.getRok();

        for (int i=0;i<cars.size(); i++){
            if(uuid.equals(cars.get(i).getUuid())){
                cars.get(i).setModel(model);
                cars.get(i).setRok(rok);
                break;
            }
        }

        return "b";
    }

    static String genFn(Request req, Response res){

        ArrayList<String> colors = new ArrayList<>();
        colors.add("blue");
        colors.add("red");
        colors.add("black");
        colors.add("green");
        colors.add("grey");

        ArrayList<String> modele = new ArrayList<>();
        modele.add("BMW");
        modele.add("Mercedes");
        modele.add("Audi");
        modele.add("Fiat");
        modele.add("Honda");



        for(int i=0; i<20;i++){

            Integer losowa = Helpers.randNumber(5);
            Integer losowaKolor = Helpers.randNumber(5);

            UUID uuid = Generators.randomBasedGenerator().generate();

            ArrayList<Airbag> poduszki = new ArrayList<>();

            ArrayList<String> miejscaPoduszek = new ArrayList<>();
            miejscaPoduszek.add("kierowca");
            miejscaPoduszek.add("pasażer");
            miejscaPoduszek.add("kanapa");
            miejscaPoduszek.add("boczne");

            for(int x=0; x<4; x++){
                Integer losowaPoduszki = Helpers.randNumber(2);
                if(losowaPoduszki == 0){
                    Airbag poduszkaNow = new Airbag(miejscaPoduszek.get(x), false);
                    poduszki.add(poduszkaNow);
                }else{
                    Airbag poduszkaNow = new Airbag(miejscaPoduszek.get(x), true);
                    poduszki.add(poduszkaNow);
                }
            }

            Integer cena = Helpers.randCost();

            ArrayList<Double> vats = new ArrayList<>();
            vats.add(0.0);
            vats.add(0.07);
            vats.add(0.22);

            Integer losowyVat = Helpers.randNumber(3);

            Integer year = Helpers.randYear();
            Integer month = Helpers.randMonth();
            Integer day = Helpers.randDay(month);

            CustomData customdata = new CustomData(day,month,year);

            ArrayList<String> photos = new ArrayList<>();


            Car carAdd = new Car(genIds, String.valueOf(uuid), modele.get(losowa),poduszki,2000+losowaKolor,colors.get(losowaKolor),false,"",customdata,cena, vats.get(losowyVat), photos);
            genCars.add(carAdd);

            genIds = genIds + 1;
        }


        Gson gson = new Gson();
        res.type("application/json");
        Type listType = new TypeToken<ArrayList<Car>>() {}.getType();
        return gson.toJson(genCars, listType );
    }

    static String getGen(Request req, Response res) {
        Gson gson = new Gson();
        res.type("application/json");
        Type listType = new TypeToken<ArrayList<Car>>() {}.getType();
        return gson.toJson(genCars, listType );
    }

    static String genFaktura(Request req, Response res){

        System.out.println("TEST");

        String model = "";
        String kolor = "";
        Integer rok = 0;
        ArrayList<Airbag> poduszki = new ArrayList<>();


        Gson gson = new Gson();

        Uuid uuidNow = gson.fromJson(req.body(), Uuid.class);

        System.out.println(uuidNow.getUuid());

        String uuid = uuidNow.getUuid();

        List<Car> lookedCarList = genCars.stream()
                .filter(a -> a.getUuid().equals(uuid))
                .toList();



//        System.out.println(lookedCarList);
//        System.out.println(lookedCarList.toString());
//        System.out.println(lookedCarList.get(0).toString());

        Car lookedCar = lookedCarList.get(0);
        //System.out.println(lookedCar.getUuid());

        model = lookedCar.getModel();
        kolor = lookedCar.getKolor();
        rok = lookedCar.getRok();
        poduszki = lookedCar.getAirbags();
        lookedCar.setFaktura(true);

//        System.out.println("=========");
//
//        for (int i=0;i<genCars.size(); i++){
//            if(uuid.equals(genCars.get(i).getUuid())){
//                model = genCars.get(i).getModel();
//                kolor = genCars.get(i).getKolor();
//                rok = genCars.get(i).getRok();
//                poduszki = genCars.get(i).getAirbags();
//                genCars.get(i).setFaktura(true);
//                break;
//            }
//        }

        Document document = new Document();

        String path = "src/main/resources/pdfs/" + uuid + ".pdf"; // lokalizacja zapisu
        try {
            PdfWriter.getInstance(document, new FileOutputStream(path));
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        document.open();
        Font font = FontFactory.getFont(FontFactory.HELVETICA, 16, BaseColor.BLACK);

        Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK);

        Paragraph p = new Paragraph("FAKTURA dla: " + uuid, fontBold);

        try {
            document.add(p);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Font fontBig = FontFactory.getFont(FontFactory.HELVETICA, 24, BaseColor.BLACK);
        Paragraph p2 = new Paragraph("model: " + model, fontBig);
        try {
            document.add(p2);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Font fontColor = FontFactory.getFont(FontFactory.HELVETICA, 16);

        switch (kolor){
            case "red":
                fontColor.setColor(BaseColor.RED);
                break;
            case "blue":
                fontColor.setColor(BaseColor.BLUE);
                break;
            case "green":
                fontColor.setColor(BaseColor.GREEN);
                break;
            case "black":
                fontColor.setColor(BaseColor.BLACK);
                break;
            case "grey":
                fontColor.setColor(BaseColor.GRAY);
                break;
        }


        Paragraph p3 = new Paragraph("kolor: " + kolor, fontColor);
        try {
            document.add(p3);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph p4 = new Paragraph("year: " + rok, font);
        try {
            document.add(p4);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        System.out.println(poduszki.toString());

        for(int i=0; i<poduszki.size(); i++){
            System.out.println(poduszki.get(i).getDiscription().toString());
            Paragraph p5 = new Paragraph("poduszka: " + poduszki.get(i).getDiscription() + "-" + poduszki.get(i).getValue(), font);
            try {
                document.add(p5);
            } catch (DocumentException e) {
                throw new RuntimeException(e);
            }
        }

        Image img = null;
        try {
            img = Image.getInstance("src/main/resources/photos/"+ model + ".jpeg");
            img.scaleAbsolute(200,100);
        } catch (BadElementException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            document.add(img);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }


        document.close();

        return "a";
    }

    private static String getFaktura(Request req, Response res) {

        String uuid = req.queryParams("uuid");

        String path = "src/main/resources/pdfs/" + uuid + ".pdf";
        System.out.println(path);

        res.type("application/octet-stream"); //
        res.header("Content-Disposition", "attachment; filename=" + uuid + ".pdf"); // nagłówek

        OutputStream outputStream = null;
        try {
            outputStream = res.raw().getOutputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            outputStream.write(Files.readAllBytes(Path.of(path))); // response pliku do przeglądarki
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return "send";

    }

    private static String getAllInv(Request req, Response res){

        String uuid = req.queryParams("name");

        String path = "src/main/resources/invoices/invoice_all_cars_" + uuid + ".pdf";
        System.out.println(path);

        res.type("application/octet-stream"); //
        res.header("Content-Disposition", "attachment; filename=invoice_all_cars_" + uuid + ".pdf"); // nagłówek

        OutputStream outputStream = null;
        try {
            outputStream = res.raw().getOutputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            outputStream.write(Files.readAllBytes(Path.of(path))); // response pliku do przeglądarki
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return "send";
    }

    private static String getByYearInv(Request req, Response res){

        String uuid = req.queryParams("name");

        String path = "src/main/resources/invoices/invoice_cars_by_time_" + uuid + ".pdf";
        System.out.println(path);

        res.type("application/octet-stream"); //
        res.header("Content-Disposition", "attachment; filename=invoice_cars_by_time_" + uuid + ".pdf"); // nagłówek

        OutputStream outputStream = null;
        try {
            outputStream = res.raw().getOutputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            outputStream.write(Files.readAllBytes(Path.of(path))); // response pliku do przeglądarki
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return "send";
    }

    private static String getByPriceInv(Request req, Response res){

        String uuid = req.queryParams("name");

        String path = "src/main/resources/invoices/invoice_cars_by_price_" + uuid + ".pdf";
        System.out.println(path);

        res.type("application/octet-stream"); //
        res.header("Content-Disposition", "attachment; filename=invoice_cars_by_price_" + uuid + ".pdf"); // nagłówek

        OutputStream outputStream = null;
        try {
            outputStream = res.raw().getOutputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            outputStream.write(Files.readAllBytes(Path.of(path))); // response pliku do przeglądarki
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return "send";
    }

    private static String genFakturaAllCars(Request req, Response res) {

        Gson gson = new Gson();
        Invoice newFaktura = new Invoice(System.currentTimeMillis(),"","firma sprzedająca auta", "nabywca", genCars);
        Document faktura = Invoices.genAllCarsInvoice(newFaktura);
        allCarsInv.add(String.valueOf(newFaktura.getTime()));

        res.type("application/json");
        Type listType = new TypeToken<ArrayList<String>>() {}.getType();
        return gson.toJson(allCarsInv, listType);
    }

    private static String genFakturaByYear(Request req, Response res) {

        System.out.println(req.body());

        Gson gson = new Gson();

        Year year = gson.fromJson(req.body(), Year.class);

        Integer rok = year.getYear();

        System.out.println(rok);
        ArrayList<Car> autaSortYear = new ArrayList<>();

        for(int i=0; i<genCars.size(); i++){
            if(genCars.get(i).getRok().equals(rok)){
                autaSortYear.add(genCars.get(i));
            }else{
                System.out.println(genCars.get(i).getRok() + " " + rok);
            }
        }


        Invoice newFaktura = new Invoice(System.currentTimeMillis(),"","firma sprzedająca auta", "nabywca", autaSortYear);
        Document faktura = Invoices.genByYearInvoice(newFaktura, rok);
        byYearInv.add(String.valueOf(newFaktura.getTime()));

        res.type("application/json");
        Type listType = new TypeToken<ArrayList<String>>() {}.getType();
        return gson.toJson(byYearInv, listType);

    }

    private static String genFakturaByPrice(Request req, Response res) {

        System.out.println(req.body());

        Gson gson = new Gson();

        Price price = gson.fromJson(req.body(), Price.class);

        Integer min = price.getMin();
        Integer max = price.getMax();


        ArrayList<Car> autaSortPrice = new ArrayList<>();

        for(int i=0; i<genCars.size(); i++){
            if(genCars.get(i).getCena() >= min && genCars.get(i).getCena() <= max){
                autaSortPrice.add(genCars.get(i));
            }else{
                System.out.println(genCars.get(i).getCena());
            }
        }


        Invoice newFaktura = new Invoice(System.currentTimeMillis(),"","firma sprzedająca auta", "nabywca", autaSortPrice);
        Document faktura = Invoices.genByPriceInvoice(newFaktura, min, max);
        byPriceInv.add(String.valueOf(newFaktura.getTime()));

        res.type("application/json");
        Type listType = new TypeToken<ArrayList<String>>() {}.getType();
        return gson.toJson(byPriceInv, listType);

    }

    static String getFakturyAll(Request req, Response res){
        Gson gson = new Gson();
        res.type("application/json");
        Type listType = new TypeToken<ArrayList<String>>() {}.getType();
        return gson.toJson(allCarsInv, listType );
    }

    static String getFakturyYear(Request req, Response res){
        Gson gson = new Gson();
        res.type("application/json");
        Type listType = new TypeToken<ArrayList<String>>() {}.getType();
        return gson.toJson(byYearInv, listType );
    }

    static String getFakturyPrice(Request req, Response res){
        Gson gson = new Gson();
        res.type("application/json");
        Type listType = new TypeToken<ArrayList<String>>() {}.getType();
        return gson.toJson(byPriceInv, listType );
    }

    static String uploadImagesToCar(Request req, Response res){
        Gson gson = new Gson();
        req.attribute("org.eclipse.jetty.multipartConfig", new MultipartConfigElement("/images"));
        SimpleDateFormat formatter = new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss");
        int index = 0;
        ArrayList<String> photosBackToWeb = new ArrayList<>();

        try {
            System.out.println("plików jest: "+req.raw().getParts().size());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
        try {
            System.out.println("parts "+req.raw().getParts());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }

        try {
            for(Part p : req.raw().getParts()){
                System.out.println(p);
                System.out.println(p.getInputStream());
                InputStream inputStream = p.getInputStream();
                // inputstream to byte
                byte[] bytes = inputStream.readAllBytes();
                Date date = new Date();
                String fileName = "car_"+formatter.format(date)+"_"+index+".jpg";
                FileOutputStream fos = new FileOutputStream("images/" + fileName);
                fos.write(bytes);
                fos.close();
                index = index + 1;
                photosBackToWeb.add(fileName);
                // dodaj do Arraylist z nazwami aut do odesłania do przeglądarki
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }


        return gson.toJson(photosBackToWeb);

    }

    public static OutputStream sendImgBack(Request req,Response res){
        res.type("image/jpeg");
        OutputStream outputStream = null;
        try {
            outputStream = res.raw().getOutputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            outputStream.write(Files.readAllBytes(Path.of("images/"+req.queryParams("path"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            outputStream.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return outputStream;
    }

    public static OutputStream sendSmallImgBack(Request req,Response res){
        res.type("image/jpeg");
        OutputStream outputStream = null;
        try {
            outputStream = res.raw().getOutputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            outputStream.write(Files.readAllBytes(Path.of("photosCars/"+req.queryParams("path"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            outputStream.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return outputStream;
    }

    private static String saveImagesToCar(Request req, Response res) {
        System.out.println(req.body());
        Gson gson = new Gson();

        Photos photos = gson.fromJson(req.body(), Photos.class);

        System.out.println(photos.getUuid());
        System.out.println(photos.getData());

        ArrayList<String> listPath = photos.getData();
        String uuidNow = photos.getUuid();

        for(int i=0; i<cars.size();i++){
            if(cars.get(i).getUuid().equals(uuidNow)){
                ArrayList<String> tempPhotos = new ArrayList<>();
                if(cars.get(i).getPhotos() == null){
                    tempPhotos = new ArrayList<>();
                }else{
                     tempPhotos = cars.get(i).getPhotos();
                }

                for(int x=0;x<listPath.size();x++){
                   tempPhotos.add(listPath.get((x)));
                }
                System.out.println(tempPhotos.toString());
                cars.get(i).setPhotos(tempPhotos);
                System.out.println(cars.get(i).getPhotos());
            }
        }

        return "saved";
    }

    private static String getPhotosToGallery(Request req, Response res){

        Gson gson = new Gson();

        Uuid uuid = gson.fromJson(req.body(), Uuid.class);
        String uuidNow = uuid.getUuid();
        ArrayList<String> list = new ArrayList<>();

        for(int i=0; i<cars.size();i++){
            if(cars.get(i).getUuid().equals(uuidNow)){
                list = cars.get(i).getPhotos();
                break;
            }
        }

        return gson.toJson(list);
    }
}





