package Finance_dashboard.com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Finance_dashboard.com.example.demo.model.FinancialRecord;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

}