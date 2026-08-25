package lk.sampath.cas_facility_paper.controller;

import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperCommentDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperGenerateRQ;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperReplicationRQ;
import lk.sampath.cas_facility_paper.service.FacilityPaperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/facilityPaper")
public class FacilityPaperController {

	private final FacilityPaperService facilityPaperService;

	public FacilityPaperController(FacilityPaperService facilityPaperService) {
		this.facilityPaperService = facilityPaperService;
	}

	@PostMapping("/draftFacilityPaper")
	public ResponseEntity<FacilityPaperDTO> draftFacilityPaper(@RequestBody FacilityPaperDTO facilityPaperDTO) {
		FacilityPaperDTO draftedPaper = facilityPaperService.draftFacilityPaper(facilityPaperDTO);
		return new ResponseEntity<>(draftedPaper, HttpStatus.OK);
	}

	@PostMapping("/draftFacilityPaperByApplicationForm")
	public ResponseEntity<FacilityPaperDTO> draftFacilityPaperByApplicationForm(
			@RequestBody FacilityPaperGenerateRQ generateRQ) {
		FacilityPaperDTO draftedPaper = facilityPaperService.draftFacilityPaperByApplicationForm(generateRQ);
		return new ResponseEntity<>(draftedPaper, HttpStatus.OK);
	}

	@PostMapping("/replicateFacilityPaper")
	public ResponseEntity<FacilityPaperDTO> replicateFacilityPaper(
			@RequestBody FacilityPaperReplicationRQ replicationRQ) {
		FacilityPaperDTO replicatedPaper = facilityPaperService.replicateFacilityPaper(replicationRQ);
		return new ResponseEntity<>(replicatedPaper, HttpStatus.OK);
	}

	@PostMapping("/addEditComment")
	public ResponseEntity<FacilityPaperDTO> addEditComment(@RequestBody FacilityPaperCommentDTO commentDTO) {
		FacilityPaperDTO response = facilityPaperService.addEditComment(commentDTO);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
