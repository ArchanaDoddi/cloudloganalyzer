package com.archana.cloudloganalyzer.controller;

import com.archana.cloudloganalyzer.dto.ServiceLogCount;
import com.archana.cloudloganalyzer.entity.LogEntry;
import com.archana.cloudloganalyzer.service.CsvExportService;
import com.archana.cloudloganalyzer.service.LogEntryService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.archana.cloudloganalyzer.dto.LogTrend;
import java.time.LocalDateTime;
import java.util.List;


@Controller
public class HomeController {

    private final LogEntryService service;
    private final CsvExportService csvExportService;

    public HomeController(LogEntryService service,
                          CsvExportService csvExportService) {
        this.service = service;
        this.csvExportService = csvExportService;
    }

    // ================= HOME =================

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("logs", service.getAllLogs());

        model.addAttribute("totalLogs", service.getTotalLogs());
        model.addAttribute("infoLogs", service.getInfoLogs());
        model.addAttribute("warnLogs", service.getWarnLogs());
        model.addAttribute("errorLogs", service.getErrorLogs());

        List<ServiceLogCount> stats = service.getServiceStatistics();
        model.addAttribute("serviceStats", stats);


        return "index";


    }

    // ================= FILTER BY LEVEL =================

    @GetMapping("/filter/{level}")
    public String filter(@PathVariable String level, Model model) {

        model.addAttribute("logs", service.getLogsByLevel(level));

        model.addAttribute("totalLogs", service.getTotalLogs());
        model.addAttribute("infoLogs", service.getInfoLogs());
        model.addAttribute("warnLogs", service.getWarnLogs());
        model.addAttribute("errorLogs", service.getErrorLogs());

        List<ServiceLogCount> stats = service.getServiceStatistics();
        model.addAttribute("serviceStats", stats);

        return "index";
    }

    // ================= SEARCH =================

    @GetMapping("/search/{keyword}")
    public String search(@PathVariable String keyword, Model model) {

        model.addAttribute("logs", service.searchLogs(keyword));

        model.addAttribute("totalLogs", service.getTotalLogs());
        model.addAttribute("infoLogs", service.getInfoLogs());
        model.addAttribute("warnLogs", service.getWarnLogs());
        model.addAttribute("errorLogs", service.getErrorLogs());

        List<ServiceLogCount> stats = service.getServiceStatistics();
        model.addAttribute("serviceStats", stats);

        return "index";
    }

    // ================= DATE FILTER =================

    @GetMapping("/date-filter")
    public String filterByDate(
            @RequestParam String start,
            @RequestParam String end,
            Model model) {

        LocalDateTime startDate =
                LocalDateTime.parse(start + "T00:00:00");

        LocalDateTime endDate =
                LocalDateTime.parse(end + "T23:59:59");

        model.addAttribute(
                "logs",
                service.getLogsBetween(startDate, endDate)
        );

        model.addAttribute("totalLogs", service.getTotalLogs());
        model.addAttribute("infoLogs", service.getInfoLogs());
        model.addAttribute("warnLogs", service.getWarnLogs());
        model.addAttribute("errorLogs", service.getErrorLogs());

        List<ServiceLogCount> stats = service.getServiceStatistics();
        model.addAttribute("serviceStats", stats);

        return "index";
    }

    // ================= ADD LOG =================

    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute("log", new LogEntry());

        return "add-log";
    }

    @PostMapping("/save")
    public String saveLog(@ModelAttribute LogEntry log) {

        service.addLog(log);

        return "redirect:/";
    }

    // ================= EDIT LOG =================

    @GetMapping("/edit/{id}")
    public String editLog(@PathVariable Long id, Model model) {

        LogEntry log = service.getLogById(id);

        model.addAttribute("log", log);

        return "add-log";
    }

    @PostMapping("/update")
    public String updateLog(@ModelAttribute LogEntry log) {

        service.updateLog(log);

        return "redirect:/";
    }

    // ================= DELETE LOG =================

    @GetMapping("/delete/{id}")
    public String deleteLog(@PathVariable Long id) {

        service.deleteLog(id);

        return "redirect:/";
    }

    // ================= EXPORT CSV =================

    @GetMapping("/export")
    public void exportLogs(HttpServletResponse response) throws Exception {

        response.setContentType("text/csv");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=logs.csv"
        );

        csvExportService.export(
                service.getAllLogs(),
                response.getWriter()
        );
    }
}