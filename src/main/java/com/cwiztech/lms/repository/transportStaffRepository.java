package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportStaff;


public interface transportStaffRepository extends JpaRepository<TransportStaff, Long> {

    // Retrieves all transport staff members currently marked as active (using uppercase 'Y')
    @Query(value = "select * from TBLTRANSPORTSTAFF  where ISACTIVE='Y'", nativeQuery = true)
    public List<TransportStaff> findActive();
	
    // Fetches a single transport staff record by its unique primary ID
    @Query(value = "select * from TBLTRANSPORTSTAFF where TRANSPORTSTAFF_ID = :id", nativeQuery = true)
    public TransportStaff findOne(@Param("id") Long id);
	
    /**
     * Advanced search to filter active transport staff by specific Employee or Staff Type.
     * Logic:
     * - EMP_ID = 0: Ignores employee filter (returns all employees).
     * - TYPE_ID = 0: Ignores staff type filter (returns all roles like Drivers, Conductors, etc.).
     * - Includes a case-insensitive check for ISACTIVE ('y' or 'Y') to ensure data consistency.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTSTAFF "
            + "WHERE (EMPLOYEE_ID = CASE WHEN :EMP_ID = 0 THEN EMPLOYEE_ID ELSE :EMP_ID END OR EMPLOYEE_ID IS NULL) "
            + "AND (STAFFTYPE_ID = CASE WHEN :TYPE_ID = 0 THEN STAFFTYPE_ID ELSE :TYPE_ID END OR STAFFTYPE_ID IS NULL) "
            + "AND (ISACTIVE='y' OR ISACTIVE='Y')", nativeQuery = true)
    List<TransportStaff> findByAdvancedSearch(
            @Param("EMP_ID") Long employeeId, 
            @Param("TYPE_ID") Long staffTypeId);

    /**
     * Advanced search for all transport staff records (Active and Inactive).
     * Useful for administrative audits or linking historical data to inactive employees.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTSTAFF "
            + "WHERE (EMPLOYEE_ID = CASE WHEN :EMP_ID = 0 THEN EMPLOYEE_ID ELSE :EMP_ID END OR EMPLOYEE_ID IS NULL) "
            + "AND (STAFFTYPE_ID = CASE WHEN :TYPE_ID = 0 THEN STAFFTYPE_ID ELSE :TYPE_ID END OR STAFFTYPE_ID IS NULL)", nativeQuery = true)
    List<TransportStaff> findAllByAdvancedSearch(
            @Param("EMP_ID") Long employeeId, 
            @Param("TYPE_ID") Long staffTypeId);
}



