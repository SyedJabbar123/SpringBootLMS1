package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportRouteStaff;


public interface transportRouteStaffRepository extends JpaRepository<TransportRouteStaff, Long> {

    // Retrieves all staff-to-route assignments that are currently marked as active
    @Query(value = "select * from TBLTRANSPORTROUTESTAFF where ISACTIVE='Y'", nativeQuery = true)
    public List<TransportRouteStaff> findActive();
	
    // Fetches a specific assignment record by its primary key ID
    @Query(value = "select * from TBLTRANSPORTROUTESTAFF where TRANSPORTROUTESTAFF_ID = :id", nativeQuery = true)
    public TransportRouteStaff findOne(@Param("id") Long id);
	
    /**
     * Advanced Search for active staff assignments with flexible filters.
     * Logic: 
     * - ROUTE_ID/STAFF_ID = 0: Ignores that filter.
     * - STAFF_IDS: Allows filtering by a list of multiple staff members.
     * - DATE_FLAG = 0: Ignores the date range.
     * - DATE_FLAG = 1: Filters between DATE_FROM and DATE_TO.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTROUTESTAFF "
            + "WHERE (TRANSPORTROUTE_ID = CASE WHEN :ROUTE_ID = 0 THEN TRANSPORTROUTE_ID ELSE :ROUTE_ID END OR TRANSPORTROUTE_ID IS NULL) "
            + "AND (CASE WHEN :STAFF_ID = 0 THEN 1=1 ELSE TRANSPORTSTAFF_ID IN (:STAFF_IDS) END OR TRANSPORTSTAFF_ID IS NULL) "
            + "AND (TRANSPORTROUTESTAFF_DATE >= CASE WHEN :DATE_FLAG = 0 THEN TRANSPORTROUTESTAFF_DATE ELSE :DATE_FROM END OR TRANSPORTROUTESTAFF_DATE IS NULL) "
            + "AND (TRANSPORTROUTESTAFF_DATE <= CASE WHEN :DATE_FLAG = 0 THEN TRANSPORTROUTESTAFF_DATE ELSE :DATE_TO END OR TRANSPORTROUTESTAFF_DATE IS NULL) "
            + "AND ISACTIVE='Y'", nativeQuery = true)
    List<TransportRouteStaff> findByAdvancedSearch(
            @Param("ROUTE_ID") Long routeId, 
            @Param("STAFF_ID") Long staffId, 
            @Param("STAFF_IDS") List<Long> staffIds,
            @Param("DATE_FLAG") Long dateFlag, 
            @Param("DATE_FROM") String dateFrom, 
            @Param("DATE_TO") String dateTo);

    /**
     * Advanced Search for all staff assignments (Active & Inactive).
     * Useful for historical scheduling reports or auditing who was assigned to a route in the past.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTROUTESTAFF "
            + "WHERE (TRANSPORTROUTE_ID = CASE WHEN :ROUTE_ID = 0 THEN TRANSPORTROUTE_ID ELSE :ROUTE_ID END OR TRANSPORTROUTE_ID IS NULL) "
            + "AND (CASE WHEN :STAFF_ID = 0 THEN 1=1 ELSE TRANSPORTSTAFF_ID IN (:STAFF_IDS) END OR TRANSPORTSTAFF_ID IS NULL) "
            + "AND (TRANSPORTROUTESTAFF_DATE >= CASE WHEN :DATE_FLAG = 0 THEN TRANSPORTROUTESTAFF_DATE ELSE :DATE_FROM END OR TRANSPORTROUTESTAFF_DATE IS NULL) "
            + "AND (TRANSPORTROUTESTAFF_DATE <= CASE WHEN :DATE_FLAG = 0 THEN TRANSPORTROUTESTAFF_DATE ELSE :DATE_TO END OR TRANSPORTROUTESTAFF_DATE IS NULL) ", nativeQuery = true)
    List<TransportRouteStaff> findAllByAdvancedSearch(
            @Param("ROUTE_ID") Long routeId, 
            @Param("STAFF_ID") Long staffId, 
            @Param("STAFF_IDS") List<Long> staffIds,
            @Param("DATE_FLAG") Long dateFlag, 
            @Param("DATE_FROM") String dateFrom, 
            @Param("DATE_TO") String dateTo);
}

