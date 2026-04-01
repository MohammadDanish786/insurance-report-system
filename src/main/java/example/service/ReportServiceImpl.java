package example.service;

import java.io.File;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import example.entity.CitizenPlan;
import example.repo.CitizenPlanRepository;
import example.request.SearchRequest;
import example.util.EmailUtils;
import example.util.ExcelGenerator;
import example.util.PdfGenerator;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class ReportServiceImpl implements ReportService {

	@Autowired
	private EmailUtils emailUtils;

	@Autowired
	private CitizenPlanRepository planRepo;

	@Autowired
	private ExcelGenerator excelGenerator;

	@Autowired
	private PdfGenerator pdfGenerator;

	@Override
	public List<String> getPlanNames() {
		return planRepo.getPlanNames();
	}

	@Override
	public List<String> getPlanStatus() {
		return planRepo.getPlanStatus();
	}

	@Override
	public List<CitizenPlan> search(SearchRequest request) {
		CitizenPlan entity = new CitizenPlan();
		if (null != request.getPlanName() && !"".equals(request.getPlanName())) {
			entity.setPlanName(request.getPlanName());
		}
		if (null != request.getPlanStatus() && !"".equals(request.getPlanStatus())) {
			entity.setPlanStatus(request.getPlanStatus());
		}
		if (null != request.getGender() && !"".equals(request.getGender())) {
			entity.setGender(request.getGender());
		}
		if (request.getStartDate() != null) {
			entity.setPlanStartDate(request.getStartDate());
		}
		if (request.getEndDate() != null) {
			entity.setPlanEndDate(request.getEndDate());
		}
		return planRepo.findAll(Example.of(entity));
	}

	@Override
	public boolean exportExcel(HttpServletResponse response) throws Exception {
	    // Create a temporary Excel file
	    File f = new File("Plans.xls");

	    // Fetch all citizen plans from the repository
	    List<CitizenPlan> plans = planRepo.findAll();

	    // Generate Excel file with the data
	    excelGenerator.generate(response, plans, f);

	    // Email details
	    String subject = "Test mail subject";
	    String body = "<h1>Test mail body</h1>";
	    String to = "ashokit.classes@gmail.com";

	    // Send email with the Excel file attached
	    emailUtils.sendEmail(subject, body, to, f);

	    // Delete the temporary file after sending
	    f.delete();

	    return true;
	}

	@Override
	public boolean exportPdf(HttpServletResponse response) throws Exception {
	    // Create a temporary PDF file
	    File f = new File("Plans.pdf");

	    // Fetch all citizen plans from the repository
	    List<CitizenPlan> plans = planRepo.findAll();

	    // Generate PDF file with the data
	    pdfGenerator.generate(response, plans, f);

	    // Email details
	    String subject = "Test mail subject";
	    String body = "<h1>Test mail body</h1>";
	    String to = "ashokit.classes@gmail.com";

	    // Send email with the PDF file attached
	    emailUtils.sendEmail(subject, body, to, f);

	    // Delete the temporary file after sending
	    f.delete();

	    return true;
	}
}