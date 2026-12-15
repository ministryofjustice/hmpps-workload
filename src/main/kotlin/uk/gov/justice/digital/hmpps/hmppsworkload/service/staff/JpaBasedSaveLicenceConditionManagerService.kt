package uk.gov.justice.digital.hmpps.hmppsworkload.service.staff

import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import uk.gov.justice.digital.hmpps.hmppsworkload.client.dto.LicenceCondition
import uk.gov.justice.digital.hmpps.hmppsworkload.client.dto.StaffMember
import uk.gov.justice.digital.hmpps.hmppsworkload.domain.AllocationReason
import uk.gov.justice.digital.hmpps.hmppsworkload.domain.SaveResult
import uk.gov.justice.digital.hmpps.hmppsworkload.jpa.entity.LicenceConditionManagerEntity
import uk.gov.justice.digital.hmpps.hmppsworkload.jpa.repository.LicenceConditionManagerRepository

@Service
class JpaBasedSaveLicenceConditionManagerService(
  private val licenceConditionManagerRepository: LicenceConditionManagerRepository,
) : SaveLicenceConditionManagerService {

  @Transactional
  override fun saveLicenceConditionManagers(
    teamCode: String,
    deliusStaff: StaffMember,
    crn: String,
    eventNumber: Int,
    reason: AllocationReason,
    loggedInUser: String,
    licenceConditions: List<LicenceCondition>,
  ): List<SaveResult<LicenceConditionManagerEntity>> = licenceConditions
    .map { licenceCondition ->
      licenceConditionManagerRepository.findFirstByCrnAndEventNumberAndLicenceConditionIdOrderByCreatedDateDesc(crn, eventNumber, licenceCondition.id)?.let { licenceConditionManagerEntity ->
        if (licenceConditionManagerEntity.staffCode == deliusStaff.code && licenceConditionManagerEntity.teamCode == teamCode) {
          SaveResult(licenceConditionManagerEntity, false)
        } else {
          licenceConditionManagerEntity.isActive = false
          licenceConditionManagerRepository.save(licenceConditionManagerEntity)
          saveLicenceConditionManagerEntity(crn, eventNumber, reason, deliusStaff, teamCode, loggedInUser, licenceCondition)
        }
      } ?: saveLicenceConditionManagerEntity(crn, eventNumber, reason, deliusStaff, teamCode, loggedInUser, licenceCondition)
    }

  @Suppress("LongParameterList")
  private fun saveLicenceConditionManagerEntity(
    crn: String,
    eventNumber: Int,
    reason: AllocationReason,
    deliusStaff: StaffMember,
    teamCode: String,
    loggedInUser: String,
    licenceCondition: LicenceCondition,
  ): SaveResult<LicenceConditionManagerEntity> {
    val licenceConditionManagerEntity = LicenceConditionManagerEntity(
      crn = crn,
      licenceConditionId = licenceCondition.id,
      staffCode = deliusStaff.code,
      teamCode = teamCode,
      createdBy = loggedInUser,
      isActive = true,
      eventNumber = eventNumber,
      allocationReason = reason,
    )
    licenceConditionManagerRepository.save(licenceConditionManagerEntity)
    return SaveResult(licenceConditionManagerEntity, true)
  }
}
