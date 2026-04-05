package com.evan.appium.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelReportUtil {

    public static void createSITReport() throws IOException {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("SIT Report");

        Row header = sheet.createRow(0);

        header.createCell(0).setCellValue("Test Case");
        header.createCell(1).setCellValue("Status");

        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("Login");
        row1.createCell(1).setCellValue("PASS");

        FileOutputStream fileOut = new FileOutputStream("SIT_Report.xlsx");
        workbook.write(fileOut);
        workbook.close();
    }
}