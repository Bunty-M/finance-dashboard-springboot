package Finance_dashboard.com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import Finance_dashboard.com.example.demo.model.FinancialRecord;
import Finance_dashboard.com.example.demo.service.FinancialRecordService;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService recordService;

    @GetMapping
    public List<FinancialRecord> getAllRecords() {
        return recordService.getAllRecords();
    }

    @PostMapping
    public FinancialRecord createRecord(@RequestBody FinancialRecord record) {
        return recordService.saveRecord(record);
    }
}