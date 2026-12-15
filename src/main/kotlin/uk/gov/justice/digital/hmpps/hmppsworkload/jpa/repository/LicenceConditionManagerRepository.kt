package uk.gov.justice.digital.hmpps.hmppsworkload.jpa.repository

import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import uk.gov.justice.digital.hmpps.hmppsworkload.jpa.entity.LicenceConditionManagerEntity
import java.math.BigInteger
import java.util.UUID

interface LicenceConditionManagerRepository : CrudRepository<LicenceConditionManagerEntity, Long> {
  fun findFirstByCrnAndEventNumberAndLicenceConditionIdOrderByCreatedDateDesc(crn: String, eventNumber: Int, licenceConditionId: BigInteger): LicenceConditionManagerEntity?
  fun findByUuid(id: UUID): LicenceConditionManagerEntity?

  @Modifying
  @Query("update LicenceConditionManagerEntity r set r.isActive= false where r.crn = ?1")
  fun setInactiveTrueFor(crn: String): Int
}
