package Finance_dashboard.com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Finance_dashboard.com.example.demo.model.FinancialRecord;
import Finance_dashboard.com.example.demo.repository.FinancialRecordRepository;

@Service
public class DashboardService {

    @Autowired
    private FinancialRecordRepository recordRepository;

    public double getTotalIncome() {
        List<FinancialRecord> records = recordRepository.findAll();
        return records.stream()
                .filter(r -> r.getType().equalsIgnoreCase("income"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public double getTotalExpense() {
        List<FinancialRecord> records = recordRepository.findAll();
        return records.stream()
                .filter(r -> r.getType().equalsIgnoreCase("expense"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public double getNetBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public Map<String, Double> getSummary() {

        double totalIncome = getTotalIncome();
        double totalExpense = getTotalExpense();
        double netBalance = totalIncome - totalExpense;

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", totalIncome);
        summary.put("totalExpense", totalExpense);
        summary.put("netBalance", netBalance);

        return summary;
    }

}