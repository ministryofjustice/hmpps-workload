package uk.gov.justice.digital.hmpps.hmppsworkload.service.staff

import uk.gov.justice.digital.hmpps.hmppsworkload.jpa.entity.LicenceConditionManagerEntity
import java.util.UUID

interface GetLicenceConditionManager {
  fun findById(id: UUID): LicenceConditionManagerEntity?
}
