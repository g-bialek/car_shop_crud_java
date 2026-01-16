import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;

public class Invoices {

    public static Document genAllCarsInvoice(Invoice inv){

        Document document = new Document();
        inv.generateTitle();
        String title = inv.getTitle();
        String path = "src/main/resources/invoices/invoice_all_cars_"+ inv.getTime() + ".pdf"; // lokalizacja zapisu

        try {
            PdfWriter.getInstance(document,new FileOutputStream(path));
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        document.open();

        Font font = FontFactory.getFont(FontFactory.HELVETICA, 16, BaseColor.BLACK);
        Font fontRed = FontFactory.getFont(FontFactory.HELVETICA, 16, BaseColor.RED);
        Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK);

        Paragraph pdfTitle = new Paragraph(title, fontBold);
        try {
            document.add(pdfTitle);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfseller = new Paragraph("Sprzedawca: " + inv.getSeller(), font);
        try {
            document.add(pdfseller);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfbuyer = new Paragraph("Nabywca: " + inv.getBuyer(), font);
        try {
            document.add(pdfbuyer);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfinfo = new Paragraph("Faktura za wszystkie auta", fontRed);
        try {
            document.add(pdfinfo);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        PdfPTable table = new PdfPTable(4);
        ArrayList<Car> cars = inv.getList();

        PdfPCell a2 = new PdfPCell(new Phrase("lp", font));
        table.addCell(a2);
        PdfPCell b2 = new PdfPCell(new Phrase("cena", font));
        table.addCell(b2);
        PdfPCell c2 = new PdfPCell(new Phrase("vat", font));
        table.addCell(c2);
        PdfPCell d2 = new PdfPCell(new Phrase("wartość", font));
        table.addCell(d2);

        for(int i=0; i<inv.getList().size(); i++){
            PdfPCell a = new PdfPCell(new Phrase(String.valueOf(i+1), font));
            table.addCell(a);
            PdfPCell b = new PdfPCell(new Phrase(String.valueOf(cars.get(i).getCena()), font));
            table.addCell(b);
            PdfPCell c = new PdfPCell(new Phrase(String.valueOf(Math.floor(cars.get(i).getVat() * 100)) + "%", font));
            table.addCell(c);
            PdfPCell d = new PdfPCell(new Phrase(String.valueOf(inv.countVatCost(cars.get(i).getCena(), cars.get(i).getVat())), font));
            table.addCell(d);
        }

        try {
            document.add(table);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph allCost = new Paragraph("DO ZAPŁATY " + inv.countCost(cars) + "PLN", fontBold);
        try {
            document.add(allCost);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        document.close();

        return document;
    }

    public static Document genByYearInvoice(Invoice inv, Integer rok){

        Document document = new Document();
        inv.generateTitle();
        String title = inv.getTitle();
        String path = "src/main/resources/invoices/invoice_cars_by_time_"+ inv.getTime() + ".pdf"; // lokalizacja zapisu

        try {
            PdfWriter.getInstance(document,new FileOutputStream(path));
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        document.open();

        Font font = FontFactory.getFont(FontFactory.HELVETICA, 16, BaseColor.BLACK);
        Font fontRed = FontFactory.getFont(FontFactory.HELVETICA, 16, BaseColor.RED);
        Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK);

        Paragraph pdfTitle = new Paragraph(title, fontBold);
        try {
            document.add(pdfTitle);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfseller = new Paragraph("Sprzedawca: " + inv.getSeller(), font);
        try {
            document.add(pdfseller);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfbuyer = new Paragraph("Nabywca: " + inv.getBuyer(), font);
        try {
            document.add(pdfbuyer);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfinfo = new Paragraph("Faktura za auta z roku: " + rok, fontRed);
        try {
            document.add(pdfinfo);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        PdfPTable table = new PdfPTable(5);
        ArrayList<Car> cars = inv.getList();

        PdfPCell a2 = new PdfPCell(new Phrase("lp", font));
        table.addCell(a2);
        PdfPCell e2 = new PdfPCell(new Phrase("rok", font));
        table.addCell(e2);
        PdfPCell b2 = new PdfPCell(new Phrase("cena", font));
        table.addCell(b2);
        PdfPCell c2 = new PdfPCell(new Phrase("vat", font));
        table.addCell(c2);
        PdfPCell d2 = new PdfPCell(new Phrase("wartość", font));
        table.addCell(d2);

        for(int i=0; i<inv.getList().size(); i++){
            PdfPCell a = new PdfPCell(new Phrase(String.valueOf(i+1), font));
            table.addCell(a);
            PdfPCell e = new PdfPCell(new Phrase(String.valueOf(rok), font));
            table.addCell(e);
            PdfPCell b = new PdfPCell(new Phrase(String.valueOf(cars.get(i).getCena()), font));
            table.addCell(b);
            PdfPCell c = new PdfPCell(new Phrase(String.valueOf(Math.floor(cars.get(i).getVat() * 100)) + "%", font));
            table.addCell(c);
            PdfPCell d = new PdfPCell(new Phrase(String.valueOf(inv.countVatCost(cars.get(i).getCena(), cars.get(i).getVat())), font));
            table.addCell(d);
        }

        try {
            document.add(table);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph allCost = new Paragraph("DO ZAPŁATY " + inv.countCost(cars) + "PLN", fontBold);
        try {
            document.add(allCost);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        document.close();

        return document;
    }

    public static Document genByPriceInvoice(Invoice inv, Integer min, Integer max){

        Document document = new Document();
        inv.generateTitle();
        String title = inv.getTitle();
        String path = "src/main/resources/invoices/invoice_cars_by_price_"+ inv.getTime() + ".pdf"; // lokalizacja zapisu

        try {
            PdfWriter.getInstance(document,new FileOutputStream(path));
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        document.open();

        Font font = FontFactory.getFont(FontFactory.HELVETICA, 16, BaseColor.BLACK);
        Font fontRed = FontFactory.getFont(FontFactory.HELVETICA, 16, BaseColor.RED);
        Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK);

        Paragraph pdfTitle = new Paragraph(title, fontBold);
        try {
            document.add(pdfTitle);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfseller = new Paragraph("Sprzedawca: " + inv.getSeller(), font);
        try {
            document.add(pdfseller);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfbuyer = new Paragraph("Nabywca: " + inv.getBuyer(), font);
        try {
            document.add(pdfbuyer);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph pdfinfo = new Paragraph("Faktura za auta w cenach: " + min + "-" + max, fontRed);
        try {
            document.add(pdfinfo);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        PdfPTable table = new PdfPTable(5);
        ArrayList<Car> cars = inv.getList();

        PdfPCell a2 = new PdfPCell(new Phrase("lp", font));
        table.addCell(a2);
        PdfPCell e2 = new PdfPCell(new Phrase("rok", font));
        table.addCell(e2);
        PdfPCell b2 = new PdfPCell(new Phrase("cena", font));
        table.addCell(b2);
        PdfPCell c2 = new PdfPCell(new Phrase("vat", font));
        table.addCell(c2);
        PdfPCell d2 = new PdfPCell(new Phrase("wartość", font));
        table.addCell(d2);

        for(int i=0; i<inv.getList().size(); i++){
            PdfPCell a = new PdfPCell(new Phrase(String.valueOf(i+1), font));
            table.addCell(a);
            PdfPCell e = new PdfPCell(new Phrase(String.valueOf(cars.get(i).getRok()), font));
            table.addCell(e);
            PdfPCell b = new PdfPCell(new Phrase(String.valueOf(cars.get(i).getCena()), font));
            table.addCell(b);
            PdfPCell c = new PdfPCell(new Phrase(String.valueOf(Math.floor(cars.get(i).getVat() * 100)) + "%", font));
            table.addCell(c);
            PdfPCell d = new PdfPCell(new Phrase(String.valueOf(inv.countVatCost(cars.get(i).getCena(), cars.get(i).getVat())), font));
            table.addCell(d);
        }

        try {
            document.add(table);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        Paragraph allCost = new Paragraph("DO ZAPŁATY " + inv.countCost(cars) + " PLN", fontBold);
        try {
            document.add(allCost);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }

        document.close();

        return document;
    }
}
