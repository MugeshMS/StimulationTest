package com.meteoros.stimulation;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    public static List<DeviceInfo> readDevices(String excelPath) {

        List<DeviceInfo> devices = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue;  

                Cell nameCell = row.getCell(0);
                Cell credCell = row.getCell(1);

                if (nameCell == null || credCell == null) continue;

                String name = nameCell.getStringCellValue();
                String credentialId = credCell.getStringCellValue();

                devices.add(new DeviceInfo(name, credentialId));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return devices;
    }
}
