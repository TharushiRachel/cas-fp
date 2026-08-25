package lk.sampath.cas_facility_paper.service.impl;

import lk.sampath.cas_facility_paper.exception.ApiRequestException;
import lk.sampath.cas_facility_paper.service.IntegrationService;
import lombok.extern.log4j.Log4j2;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.CallableStatement;
import java.sql.Types;

@Service
@Log4j2
public class IntegrationServiceImpl implements IntegrationService {

	private static final String GET_FP_REFERENCE = "{? = call GET_FP_REFERANCE}";

	private final Object fpRefGuard = new Object();
	private final JdbcTemplate jdbcTemplate;

	public IntegrationServiceImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public String getFpRefNumber() {
		synchronized (fpRefGuard) {
			try {
				String ref = jdbcTemplate.execute(GET_FP_REFERENCE, (CallableStatement cs) -> {
					cs.registerOutParameter(1, Types.VARCHAR);
					cs.execute();
					return cs.getString(1);
				});
				log.info("Facility paper ref generated {}", ref);
				return ref;
			} catch (Exception e) {
				log.error("ERROR : Failed to generate facility paper reference number", e);
				throw new ApiRequestException("Failed to generate facility paper reference number", e);
			}
		}
	}
}
