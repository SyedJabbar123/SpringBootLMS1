package com.cwiztech.lms.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.RouteStop;

public interface routeStopRepository extends JpaRepository<RouteStop, Long> {

    // Retrieves all route stops that are currently marked as active
    @Query(value = "select * from TBLROUTESTOP where ISACTIVE='Y'", nativeQuery = true)
    public List<RouteStop> findActive();
	
    // Fetches a single route stop record by its primary ID
    @Query(value = "select * from TBLROUTESTOP where ROUTESTOP_ID = :id", nativeQuery = true)
    public RouteStop findOne(@Param("id") Long id);
	
    // Perform a partial text search on the Route Stop Name for active records
//    @Query(value = "SELECT * FROM TBLROUTESTOP "
//            + "WHERE (ROUTESTOP_NAME LIKE %?1%) "
//            + "AND ISACTIVE='Y'", nativeQuery = true)
//    List<RouteStop> findBySearch(String search);

    /**
     * Filters active route stops by Route or Location.
     * Logic: If ID is 0, the filter is ignored (returns all). 
     * If ID > 0, it filters specifically for that record.
     */
    @Query(value = "SELECT * FROM TBLROUTESTOP "
            + "WHERE (TRANSPORTROUTE_ID = CASE WHEN :ROUTE_ID = 0 THEN TRANSPORTROUTE_ID ELSE :ROUTE_ID END OR TRANSPORTROUTE_ID IS NULL) "
            + "AND (LOCATION_ID = CASE WHEN :LOC_ID = 0 THEN LOCATION_ID ELSE :LOC_ID END OR LOCATION_ID IS NULL) "
            + "AND ISACTIVE='Y'", nativeQuery = true)
    List<RouteStop> findByAdvancedSearch(
            @Param("ROUTE_ID") Long routeId, 
            @Param("LOC_ID") Long locationId);

    /**
     * Filters all route stops (including inactive ones) by Route or Location.
     * Useful for administrative history or reporting where inactive stops are still relevant.
     */
    @Query(value = "SELECT * FROM TBLROUTESTOP "
            + "WHERE (TRANSPORTROUTE_ID = CASE WHEN :ROUTE_ID = 0 THEN TRANSPORTROUTE_ID ELSE :ROUTE_ID END OR TRANSPORTROUTE_ID IS NULL) "
            + "AND (LOCATION_ID = CASE WHEN :LOC_ID = 0 THEN LOCATION_ID ELSE :LOC_ID END OR LOCATION_ID IS NULL)", nativeQuery = true)
    List<RouteStop> findAllByAdvancedSearch(
            @Param("ROUTE_ID") Long routeId, 
            @Param("LOC_ID") Long locationId);
}
