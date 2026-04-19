package re.edu.ss10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import re.edu.ss10.entity.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    @Query("select p from Patient p")
    List<Patient> findAllPatients();

    @Query("select p from Patient p where p.id = :id")
    Optional<Patient> findPatientById(@Param("id") Long id);

    @Query("select case when count(p) > 0 then true else false end from Patient p where p.email = :email")
    boolean existsPatientByEmail(@Param("email") String email);

}
