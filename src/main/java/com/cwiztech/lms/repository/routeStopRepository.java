package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.RouteStop;
public interface routeStopRepository extends JpaRepository<RouteStop, Long> {
	@Query(value = "select * from TBLROUTESTOP where ISACTIVE='Y'", nativeQuery = true)
	public List<RouteStop> findActive();
	
	@Query(value = "select * from TBLROUTESTOP where ROUTESTOP_ID = :id", nativeQuery = true)
   public RouteStop findOne(@Param("id") Long id);
}
