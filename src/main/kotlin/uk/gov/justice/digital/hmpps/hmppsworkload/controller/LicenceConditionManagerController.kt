package uk.gov.justice.digital.hmpps.hmppsworkload.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import jakarta.persistence.EntityNotFoundException
import org.springframework.http.MediaType
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import uk.gov.justice.digital.hmpps.hmppsworkload.domain.LicenceConditionManagerDetails
import uk.gov.justice.digital.hmpps.hmppsworkload.service.staff.GetLicenceConditionManager
import java.time.ZonedDateTime
import java.util.UUID

@RestController
@RequestMapping(produces = [MediaType.APPLICATION_JSON_VALUE])
class LicenceConditionManagerController(private val getLicenceConditionManager: GetLicenceConditionManager) {

  @Operation(summary = "Get Licence Condition Manager by ID")
  @ApiResponses(
    value = [
      ApiResponse(responseCode = "200", description = "OK"),
      ApiResponse(responseCode = "404", description = "Result Not Found"),
    ],
  )
  @PreAuthorize("hasRole('ROLE_MANAGE_A_WORKFORCE_ALLOCATE') or hasRole('ROLE_WORKLOAD_READ')")
  @GetMapping("\${licenceCondition.manager.getByIdPath}")
  suspend fun getLicenceConditionManagerById(@PathVariable(required = true) id: UUID): LicenceConditionManagerDetails {
    var licenceConditionManager = getLicenceConditionManager.findById(id)?.let { licenceConditionManagerEntity -> LicenceConditionManagerDetails.from(licenceConditionManagerEntity) } ?: run {
      throw EntityNotFoundException("Event Manager not found for id $id")
    }
    if (licenceConditionManager.createdDate.isBefore(ZonedDateTime.now().minusMinutes(5))) {
      licenceConditionManager.createdDate = ZonedDateTime.now()
    }
    return licenceConditionManager
  }
}
