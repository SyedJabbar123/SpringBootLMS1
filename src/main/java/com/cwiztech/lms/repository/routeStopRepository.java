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

	@Query(value = "select * from TBLROUTESTOP where ROUTESTOP_ID in (:ids)", nativeQuery = true)
	public List<RouteStop> findByIDs(@Param("ids") List<Integer> ids);

	@Query(value = "select * from TBLROUTESTOP "
			+ "where (ROUTESTOP_NAME like ?1) "
			+ "and ISACTIVE='Y'", nativeQuery = true)
	public List<RouteStop> findBySearch(String search);

	@Query(value = "select * from TBLROUTESTOP "
			+ "where (ROUTESTOP_NAME like ?1)", nativeQuery = true)
	public List<RouteStop> findAllBySearch(String search);

	@Query(value = "select * from TBLROUTESTOP " 
			+ "where (CASE WHEN :TRANSPORTROUTE_ID = 0 THEN TRANSPORTROUTE_ID=TRANSPORTROUTE_ID ELSE TRANSPORTROUTE_ID IN (:TRANSPORTROUTE_IDS) END or TRANSPORTROUTE_ID is NULL) "
			+ "and (CASE WHEN :LOCATION_ID = 0 THEN LOCATION_ID=LOCATION_ID ELSE LOCATION_ID IN (:LOCATION_IDS) END or LOCATION_ID is NULL) "
			+ "and ISACTIVE='Y'", nativeQuery = true)
	List<RouteStop> findByAdvancedSearch(
			@Param("TRANSPORTROUTE_ID") Long TRANSPORTROUTE_ID, @Param("TRANSPORTROUTE_IDS") List<Integer> TRANSPORTROUTE_IDS,
			@Param("LOCATION_ID") Long LOCATION_ID, @Param("LOCATION_IDS") List<Integer> LOCATION_IDS
	);

	@Query(value = "select * from TBLROUTESTOP " 
			+ "where (CASE WHEN :TRANSPORTROUTE_ID = 0 THEN TRANSPORTROUTE_ID=TRANSPORTROUTE_ID ELSE TRANSPORTROUTE_ID IN (:TRANSPORTROUTE_IDS) END or TRANSPORTROUTE_ID is NULL) "
			+ "and (CASE WHEN :LOCATION_ID = 0 THEN LOCATION_ID=LOCATION_ID ELSE LOCATION_ID IN (:LOCATION_IDS) END or LOCATION_ID is NULL)", nativeQuery = true)
	List<RouteStop> findAllByAdvancedSearch(   
			@Param("TRANSPORTROUTE_ID") Long TRANSPORTROUTE_ID, @Param("TRANSPORTROUTE_IDS") List<Integer> TRANSPORTROUTE_IDS,
			@Param("LOCATION_ID") Long LOCATION_ID, @Param("LOCATION_IDS") List<Integer> LOCATION_IDS
	);
}