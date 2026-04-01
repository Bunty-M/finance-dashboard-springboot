package Finance_dashboard.com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import Finance_dashboard.com.example.demo.model.FinancialRecord;
import Finance_dashboard.com.example.demo.repository.FinancialRecordRepository;

@Service
public class FinancialRecordService {

    @Autowired
    private FinancialRecordRepository recordRepository;

    public List<FinancialRecord> getAllRecords() {
        return recordRepository.findAll();
    }

    public FinancialRecord saveRecord(FinancialRecord record) {
        record.setDate(java.time.LocalDate.now());
        return recordRepository.save(record);
    }
}