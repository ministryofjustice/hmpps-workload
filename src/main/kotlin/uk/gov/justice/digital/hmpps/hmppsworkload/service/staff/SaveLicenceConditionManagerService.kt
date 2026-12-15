package uk.gov.justice.digital.hmpps.hmppsworkload.service.staff

import uk.gov.justice.digital.hmpps.hmppsworkload.client.dto.LicenceCondition
import uk.gov.justice.digital.hmpps.hmppsworkload.client.dto.StaffMember
import uk.gov.justice.digital.hmpps.hmppsworkload.domain.AllocationReason
import uk.gov.justice.digital.hmpps.hmppsworkload.domain.SaveResult
import uk.gov.justice.digital.hmpps.hmppsworkload.jpa.entity.LicenceConditionManagerEntity

interface SaveLicenceConditionManagerService {
  @Suppress("LongParameterList")
  fun saveLicenceConditionManagers(teamCode: String, deliusStaff: StaffMember, crn: String, eventNumber: Int, reason: AllocationReason, loggedInUser: String, licenceConditions: List<LicenceCondition>): List<SaveResult<LicenceConditionManagerEntity>>
}
