package example.util;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.util.List;

import org.springframework.stereotype.Component;

import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import example.entity.CitizenPlan;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class PdfGenerator {

	public void generate(HttpServletResponse response, List<CitizenPlan> plans, File f) throws Exception {
	    Document document = new Document(PageSize.A4);
	    
	    // Sirf Local File mein write karein pehle
	    PdfWriter.getInstance(document, new FileOutputStream(f));
	    
	    document.open();
	    Paragraph p = new Paragraph("Citizen Plans Report");
	    p.setAlignment(Paragraph.ALIGN_CENTER);
	    document.add(p);
	    document.add(new Paragraph(" "));

	    PdfPTable table = new PdfPTable(6);
	    table.setWidthPercentage(100);
	    table.addCell("Id"); table.addCell("Name"); table.addCell("Plan");
	    table.addCell("Status"); table.addCell("Start Date"); table.addCell("End Date");

	    for (CitizenPlan plan : plans) {
	        table.addCell(String.valueOf(plan.getCitizenId()));
	        table.addCell(plan.getCitizenName());
	        table.addCell(plan.getPlanName());
	        table.addCell(plan.getPlanStatus());
	        table.addCell(plan.getPlanStartDate() != null ? plan.getPlanStartDate().toString() : "N/A");
	        table.addCell(plan.getPlanEndDate() != null ? plan.getPlanEndDate().toString() : "N/A");
	    }

	    document.add(table);
	    document.close(); // File save ho gayi

	    // Ab wahi saved file browser ko bhejye (Download ke liye)
	    Files.copy(f.toPath(), response.getOutputStream());
	    response.getOutputStream().flush();
	}
}