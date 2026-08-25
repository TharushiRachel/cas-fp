package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.BasicInformationType;
import lk.sampath.cas_facility_paper.enums.CourtesyTitles;
import lk.sampath.cas_facility_paper.enums.CustomerIdentificationType;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "T_AF_BASIC_INFORMATION")
@Data
public class AfBasicInformation {

    @Id
    @Column(name = "BASIC_INFORMATION_ID")
    private Integer basicInformationID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APPLICATION_FORM_ID")
    @ToString.Exclude
    private ApplicationForm applicationForm;

    @Enumerated(EnumType.STRING)
    @Column(name = "TITLE")
    private CourtesyTitles title;

    @Enumerated(EnumType.STRING)
    @Column(name = "TYPE")
    private BasicInformationType type;

    @Column(name = "NAME_WITH_INITIAL")
    private String nameWithInitials;

    @Column(name = "INITIAL_PRESENTATION")
    private String initialRepresentation;

    @Column(name = "NAME_OF_BUSINESS")
    private String nameOfBusiness;

    @Column(name = "REGISTRATION_NO")
    private String registrationNo;

    @Column(name = "CONSTITUTION")
    private String constitution;

    @Column(name = "DATE_OF_INCORPORATE")
    private LocalDateTime dateOfIncorporate;

    @Column(name = "DATE_OF_COMMENCEMENT")
    private LocalDateTime dateOfCommencement;

    @Column(name = "DATE_OF_REGISTRATION")
    private LocalDateTime dateOfRegistration;

    @Column(name = "CITIZENSHIP")
    private String citizenship;

    @Column(name = "PRIVATE_ADDRESS")
    private String privateAddress;

    @Column(name = "OFFICE_ADDRESS")
    private String officialAddress;

    @Column(name = "BUSINESS_ADDRESS")
    private String businessAddress;

    @Column(name = "TEL_NUMBER")
    private String telNumber;

    @Column(name = "PLACE_OF_BIRTH")
    private String placeOfBirth;

    @Column(name = "NATIONALITY")
    private String nationality;

    @Column(name = "EMPLOYMENT")
    private String employment;

    @Column(name = "EMPLOYER")
    private String employer;

    @Column(name = "HIGHEST_EDU_ACHIEVEMENT")
    private String highestEduAchievement;

    @Column(name = "POSITION")
    private String position;

    @Column(name = "NO_YEARS_EMPLOYMENT")
    private String noOfYearsEmployment;

    @Column(name = "CAPITAL_AUTHORIZED")
    private String capitalAuthorized;

    @Column(name = "CAPITAL_ISSUED")
    private String capitalIssued;

    @Column(name = "CAPITAL_PAID_UP")
    private String capitalPaidUp;

    @Enumerated(EnumType.STRING)
    @Column(name = "PRIMARY_INFORMATION")
    private YesNo primaryInformation;

    @Enumerated(EnumType.STRING)
    @Column(name = "IDENTIFICATION_TYPE")
    private CustomerIdentificationType identificationType;

    @Column(name = "IDENTIFICATION_NO")
    private String identificationNo;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AF_CUSTOMER_ID")
    @ToString.Exclude
    private AfCustomer afCustomer;
}
