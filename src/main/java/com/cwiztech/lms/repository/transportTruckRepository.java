
package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportTruck;


public interface transportTruckRepository extends JpaRepository<TransportTruck, Long> {

    // Retrieves all vehicles that are currently marked as active in the fleet
    @Query(value = "select * from TBLTRANSPORTTRUCK   where ISACTIVE='Y'", nativeQuery = true)
    public List<TransportTruck> findActive();
	
    // Fetches a specific truck record by its unique primary database ID
    @Query(value = "select * from TBLTRANSPORTTRUCK where TRANSPORTTRUCK_ID = :id", nativeQuery = true)
    public TransportTruck findOne(@Param("id") Long id);
	
    // Searches for active trucks using a partial match on the Truck Number/Plate
//    @Query(value = "SELECT * FROM TBLTRANSPORTTRUCK "
//            + "WHERE (TRANSPORTTRUCK_NO LIKE %?1%) "
//            + "AND ISACTIVE='Y'", nativeQuery = true)
//    List<TransportTruck> findBySearch(String search);

    /**
     * Advanced Search to filter trucks by product type and registration date range.
     * Logic Breakdown:
     * - ITEM_ID = 0: Ignores the product item filter (returns all trucks).
     * - DATE_FLAG = 0: Ignores the registration date range.
     * - DATE_FLAG = 1: Returns trucks registered between DATE_FROM and DATE_TO.
     * - ISACTIVE='Y': Restricts results to active fleet members.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTTRUCK "
            + "WHERE (PRODUCTITEM_ID = CASE WHEN :ITEM_ID = 0 THEN PRODUCTITEM_ID ELSE :ITEM_ID END OR PRODUCTITEM_ID IS NULL) "
            + "AND (TRUCKREGISTRATION_DATE >= CASE WHEN :DATE_FLAG = 0 THEN TRUCKREGISTRATION_DATE ELSE :DATE_FROM END OR TRUCKREGISTRATION_DATE IS NULL) "
            + "AND (TRUCKREGISTRATION_DATE <= CASE WHEN :DATE_FLAG = 0 THEN TRUCKREGISTRATION_DATE ELSE :DATE_TO END OR TRUCKREGISTRATION_DATE IS NULL) "
            + "AND ISACTIVE='Y'", nativeQuery = true)
    List<TransportTruck> findByAdvancedSearch(
            @Param("ITEM_ID") Long itemId, 
            @Param("DATE_FLAG") Long dateFlag, 
            @Param("DATE_FROM") String dateFrom, 
            @Param("DATE_TO") String dateTo);
}