package uk.gov.justice.digital.hmpps.hmppsworkload.domain

import com.fasterxml.jackson.annotation.JsonCreator
import io.swagger.v3.oas.annotations.media.Schema
import uk.gov.justice.digital.hmpps.hmppsworkload.jpa.entity.LicenceConditionManagerEntity
import java.math.BigInteger
import java.time.ZonedDateTime
import java.util.UUID

data class LicenceConditionManagerDetails @JsonCreator constructor(
  @Schema(description = "Probation Practitioner ID")
  val id: UUID,
  @Schema(description = "Staff Code")
  val staffCode: String,
  @Schema(description = "Team Code")
  val teamCode: String,
  @Schema(description = "Created date")
  var createdDate: ZonedDateTime,
  @Schema(description = "Licence Condition ID")
  val licenceConditionId: BigInteger,
  @Schema(description = "event number")
  val eventNumber: Int?,
  @Schema(description = "Allocation reason")
  val allocationReason: AllocationReason?,
) {
  companion object {
    fun from(licenceConditionManagerEntity: LicenceConditionManagerEntity): LicenceConditionManagerDetails = LicenceConditionManagerDetails(licenceConditionManagerEntity.uuid, licenceConditionManagerEntity.staffCode, licenceConditionManagerEntity.teamCode, licenceConditionManagerEntity.createdDate!!, licenceConditionManagerEntity.licenceConditionId, licenceConditionManagerEntity.eventNumber, licenceConditionManagerEntity.allocationReason)
  }
}
