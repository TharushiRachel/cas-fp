package lk.sampath.cas_facility_paper.entity.common;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@MappedSuperclass
public class UserTrackableEntity implements Serializable {

  @CreatedDate
  @Column(name = "CREATED_DATE")
  private LocalDateTime createdDate;

  @CreatedBy
  @Column(name = "CREATED_BY", updatable = false)
  private String createdBy;

  @LastModifiedDate
  @Column(name = "MODIFIED_DATE")
  private LocalDateTime modifiedDate;

  @LastModifiedBy
  @Column(name = "MODIFIED_BY")
  private String modifiedBy;

}
