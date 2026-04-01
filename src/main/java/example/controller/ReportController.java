package example.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import example.entity.CitizenPlan;
import example.request.SearchRequest;
import example.service.ReportService;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class ReportController {

	@Autowired
	private ReportService service;

	@GetMapping("/pdf")
	public void pdfExport(HttpServletResponse response) throws Exception {
		// Browser ko batane ke liye ki ye PDF hai
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "attachment;filename=Plans.pdf");
		
		service.exportPdf(response);
		
		// Flush karna zaroori hai taaki download complete ho
		response.getOutputStream().flush();
	}

	@GetMapping("/excel")
	public void excelExport(HttpServletResponse response) throws Exception {
		// Browser ko batane ke liye ki ye Excel (.xls) hai
		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment;filename=Plans.xls");
		
		service.exportExcel(response);
		
		// Flush karna zaroori hai taaki download complete ho
		response.getOutputStream().flush();
	}

	@PostMapping("/search")
	public String handleSearch(@ModelAttribute("search") SearchRequest request, Model model) {
		List<CitizenPlan> plansList = service.search(request);
		model.addAttribute("plans", plansList);
		init(model);
		return "index";
	}

	@GetMapping("/")
	public String indexPage(Model model) {
		model.addAttribute("search", new SearchRequest());
		init(model);
		return "index"; 
	}

	private void init(Model model) {
		model.addAttribute("names", service.getPlanNames());
		model.addAttribute("status", service.getPlanStatus());
	}
}