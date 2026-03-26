package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportRouteStaff;
public interface transportRouteStaffRepository extends JpaRepository<TransportRouteStaff, Long> {
	@Query(value = "select * from TBLTRANSPORTROUTESTAFF where ISACTIVE='Y'", nativeQuery = true)
	public List<TransportRouteStaff> findActive();
	
	@Query(value = "select * from TBLTRANSPORTROUTESTAFF where TRANSPORTROUTESTAFF_ID = :id", nativeQuery = true)
   public TransportRouteStaff findOne(@Param("id") Long id);
}

