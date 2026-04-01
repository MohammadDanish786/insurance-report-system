package example.util;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Component;

import example.entity.CitizenPlan;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ExcelGenerator {

	public void generate(HttpServletResponse response, List<CitizenPlan> records, File file) throws Exception {

		// 1. Workbook aur Sheet banaiye
		Workbook workbook = new HSSFWorkbook(); 
		Sheet sheet = workbook.createSheet("plans-data");

		// 2. Header Row setup
		Row headerRow = sheet.createRow(0);
		headerRow.createCell(0).setCellValue("ID");
		headerRow.createCell(1).setCellValue("Citizen Name");
		headerRow.createCell(2).setCellValue("Plan Name");
		headerRow.createCell(3).setCellValue("Plan Status");
		headerRow.createCell(4).setCellValue("Start Date");
		headerRow.createCell(5).setCellValue("End Date");
		headerRow.createCell(6).setCellValue("Benefit Amt");

		// 3. Data Rows loop
		int dataRowIndex = 1;
		for (CitizenPlan plan : records) {
			Row dataRow = sheet.createRow(dataRowIndex);
			dataRow.createCell(0).setCellValue(plan.getCitizenId());
			dataRow.createCell(1).setCellValue(plan.getCitizenName());
			dataRow.createCell(2).setCellValue(plan.getPlanName());
			dataRow.createCell(3).setCellValue(plan.getPlanStatus());
			
			dataRow.createCell(4).setCellValue(plan.getPlanStartDate() != null ? plan.getPlanStartDate().toString() : "N/A");
			dataRow.createCell(5).setCellValue(plan.getPlanEndDate() != null ? plan.getPlanEndDate().toString() : "N/A");
			
			if (plan.getBenefitAmt() != null) {
				dataRow.createCell(6).setCellValue(plan.getBenefitAmt());
			} else {
				dataRow.createCell(6).setCellValue(0.0);
			}
			dataRowIndex++;
		}
		// ExcelGenerator.java mein generate method ke end mein ye kijiye
		FileOutputStream fos = new FileOutputStream(file);
		workbook.write(fos);
		fos.flush(); // Data ko physical file mein push kijiye
		fos.close(); // File ko unlock kijiye
		workbook.close();

		// Browser download logic
		Files.copy(file.toPath(), response.getOutputStream());
		response.getOutputStream().flush();
	}
}