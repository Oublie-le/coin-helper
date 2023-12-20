package com.example.coinhelper.utils;
import static android.content.Context.MODE_PRIVATE;

import com.example.coinhelper.Bean.Details;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import android.content.Context;

public class ExportUtil {

    public static boolean exportToExcel(List<Details> detailsList, String filePath) {
        Workbook workbook = new XSSFWorkbook();

        // 创建一个工作表
        Sheet sheet = workbook.createSheet("Details");

        // 创建表头
        String[] header = {"ID", "用户名", "日期", "类型", "支出/收入", "备注"};
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < header.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(header[i]);
        }

        // 写入数据
        int rowNum = 1;
        for (Details details : detailsList) {
            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(details.getId());
            row.createCell(1).setCellValue(details.getUsername());
            row.createCell(2).setCellValue(details.getDate());
            row.createCell(3).setCellValue(details.getOperation());
            row.createCell(4).setCellValue(details.getMoney());
            row.createCell(5).setCellValue(details.getOther());
        }

        // 将工作簿写入输出流
        try (FileOutputStream outputStream = new FileOutputStream(filePath)) {
            workbook.write(outputStream);
            workbook.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public static Boolean exportToTxt(Context context,List<Details> detailsList, String filePath){
        String head = "\tID\t用户名\t日期\t\t类型\t\t支出/收入\t\t\t 备注\t\t\t\n";
        try{
            FileOutputStream fos = context.openFileOutput(filePath, Context.MODE_PRIVATE);
            fos.write(head.getBytes(StandardCharsets.UTF_8));
            for (Details details : detailsList) {
                String detailsString = String.format(
                        "\t%d  %s  %s  %s  %.2f  %s\n",
                        details.getId(),
                        details.getUsername(),
                        details.getDate(),
                        details.getOperation(),
                        details.getMoney(),
                        details.getOther()
                );
                fos.write(detailsString.getBytes(StandardCharsets.UTF_8));
            }
            fos.close();
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }

    }

}
