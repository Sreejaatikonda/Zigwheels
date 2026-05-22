package utils;


import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebElement;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;


public class ExcelWriter {

    XSSFWorkbook wb;
    XSSFSheet sheet;

    public ExcelWriter(String sheetName){
        wb = new XSSFWorkbook();
        sheet = wb.createSheet(sheetName);
    }

    public void saveToFile(String filePath){
        try{
            FileOutputStream writer = new FileOutputStream(filePath);
            wb.write(writer);
            wb.close();
            writer.close();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }


    public void writeUsedCars(List<WebElement> usedCars){
        XSSFRow headerRow = sheet.createRow(0);
        XSSFCell headerCell = headerRow.createCell(0);
        headerCell.setCellValue("Popular Models");

        for(int i=0; i<usedCars.size(); i++){
            XSSFRow currRow = sheet.createRow(i+1);
            XSSFCell currCell = currRow.createCell(0);
            currCell.setCellValue(usedCars.get(i).getText());
        }

    }

    public void headerForBikes(){
        XSSFRow headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Name");
        headerRow.createCell(1).setCellValue("Price");
        headerRow.createCell(2).setCellValue("Launch Date");

    }
    public void writeBikes(String name, String price, String date, int rowIndex){
        XSSFRow currRow = sheet.createRow(rowIndex+1);
        XSSFCell nameCell = currRow.createCell(0);
        nameCell.setCellValue(name);
        XSSFCell priceCell = currRow.createCell(1);
        priceCell.setCellValue(price);
        XSSFCell dateCell = currRow.createCell(2);
        dateCell.setCellValue(date);


    }
    /*public static void Excelvalues(String Brand_Name, String Price, String Expected_Launch_Date, int row) throws IOException {
        FileOutputStream file=new FileOutputStream("C:\\Users\\2487752\\IdeaProjects\\practice\\src\\main\\java\\utils\\Upcoming.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook(file);
        XSSFSheet sheet= workbook.getSheet("Sheet1");
        XSSFRow R= sheet.createRow(row);
        R.createCell(0).setCellValue(Brand_Name);
        R.createCell(1).setCellValue(Price);
        R.createCell(2).setCellValue(Expected_Launch_Date);
        file.close();
        FileOutputStream fos= new FileOutputStream("C:\\Users\\2487752\\IdeaProjects\\practice\\src\\main\\java\\utils\\Upcoming.xlsx");
        workbook.write(fos);
        workbook.close();
        fos.close();
    }*/
}
