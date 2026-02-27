package utils;

import java.io.*;
import java.util.*;

import org.apache.poi.ss.usermodel.*;

public class ExcelReader {
    public static List<Map<String, String>> readLoginData() throws IOException {
        //we store all rows in a List.
        List<Map<String, String>> dataList = new ArrayList<>();

        //FileInputStream gets the data in bytes
        FileInputStream fis = new FileInputStream("testData/LoginTest.xlsx");
        //Create a workbook of the file provided
        Workbook workbook = WorkbookFactory.create(fis);
        //get the sheet details
        Sheet sheet = workbook.getSheet("Sheet1");
        //Get the headers
        Row headerRow = sheet.getRow(0);

        for(int i =1; i<= sheet.getLastRowNum() ; i++){
            Row row = sheet.getRow(i);
            Map<String, String> rowData = new HashMap<>();

            for (int j=0; j< headerRow.getLastCellNum();j++){
                String key = headerRow.getCell(j).getStringCellValue();
                String value = row.getCell(j).getStringCellValue();

                rowData.put(key, value);
            }
            //add the map data into lists
            dataList.add(rowData);
        }
        //workbook and file is closed so as the files don't get locked and data is not leaked
        workbook.close();
        fis.close();

        return dataList;
    }
}
