package re.exam.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.exam.entity.ErrorLog;

public interface ErrorLogRepository extends JpaRepository<ErrorLog, Long> {
}