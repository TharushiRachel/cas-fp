package lk.sampath.cas_facility_paper.service;

import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperCommentDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperGenerateRQ;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperReplicationRQ;

public interface FacilityPaperService {

	FacilityPaperDTO draftFacilityPaper(FacilityPaperDTO facilityPaperDTO);

	FacilityPaperDTO draftFacilityPaperByApplicationForm(FacilityPaperGenerateRQ generateRQ);

	FacilityPaperDTO replicateFacilityPaper(FacilityPaperReplicationRQ replicationRQ);

	FacilityPaperDTO addEditComment(FacilityPaperCommentDTO commentDTO);
}
