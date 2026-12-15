package uk.gov.justice.digital.hmpps.hmppsworkload.service.staff

import org.springframework.stereotype.Service
import uk.gov.justice.digital.hmpps.hmppsworkload.jpa.entity.LicenceConditionManagerEntity
import uk.gov.justice.digital.hmpps.hmppsworkload.jpa.repository.LicenceConditionManagerRepository
import java.util.UUID

@Service
class JpaBasedGetLicenceConditionManager(private val licenceConditionManagerRepository: LicenceConditionManagerRepository) : GetLicenceConditionManager {
  override fun findById(id: UUID): LicenceConditionManagerEntity? = licenceConditionManagerRepository.findByUuid(id)
}
