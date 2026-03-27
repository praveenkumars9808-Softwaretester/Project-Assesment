package com.sd.testutils;

import java.util.List;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutils {

    public void writeData(String filePath, List<String[]> data)  {

        XSSFWorkbook wb = new XSSFWorkbook();
        XSSFSheet sheet = wb.createSheet("Products");

        int rowNum = 0;

        for (String[] rowData : data) {
            Row row = sheet.createRow(rowNum++);
            for (int i = 0; i < rowData.length; i++) {
                row.createCell(i).setCellValue(rowData[i]);
            }
        }

        try {
        FileOutputStream fos = new FileOutputStream(filePath);
        wb.write(fos);
        wb.close();
        }
        catch(IOException e)
        {
        	e.printStackTrace();
        }
    }
}