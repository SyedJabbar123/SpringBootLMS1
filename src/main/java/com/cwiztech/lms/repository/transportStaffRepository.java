package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportStaff;
public interface transportStaffRepository extends JpaRepository<TransportStaff, Long> {
	@Query(value = "select * from TBLTRANSPORTSTAFF  where ISACTIVE='Y'", nativeQuery = true)
	public List<TransportStaff> findActive();
	
	@Query(value = "select * from TBLTRANSPORTSTAFF where TRANSPORTSTAFF_ID = :id", nativeQuery = true)
   public TransportStaff findOne(@Param("id") Long id);
}




