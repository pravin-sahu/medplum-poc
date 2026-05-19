package com.mb;
import com.mb.common.entities.*;
import com.mb.common.enums.Gender;
import com.mb.common.enums.RoleName;
import com.mb.common.repository.*;
import com.mb.common.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements ApplicationRunner {

    private final RoleRepository roleRepository;
    private final StaffAccountRepository staffRepository;

    private final PatientRepository patientRepository;
    private final TestCatalogueRepository testCatalogueRepository;
    private final PasswordEncoder passwordEncoder;

    @Override   
    public void run(ApplicationArguments args) throws Exception {
        seedRoles();
        seedStaff();
        seedPatients();
        seedTestCatalogue();
        log.info("✅ Seeding complete");
    }

    // -----------------------------------------------

    private void seedRoles() {
        if (roleRepository.count() > 0) {
            log.info("Roles already seeded, skipping...");
            return;
        }

        roleRepository.save(new Role( RoleName.ROLE_ADMIN));
        roleRepository.save(new Role(RoleName.ROLE_RECEPTIONIST));
        log.info("Roles seeded");
    }

    // -----------------------------------------------

    private void seedStaff() {
        if (staffRepository.count() > 0) {
            log.info("Staff already seeded, skipping...");
            return;
        }

        Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                .orElseThrow(() -> new RuntimeException("Admin role not found"));

        Role receptionistRole = roleRepository.findByName(RoleName.ROLE_RECEPTIONIST)
                .orElseThrow(() -> new RuntimeException("Receptionist role not found"));

        StaffAccount admin = new StaffAccount();
        admin.setName("Lab Admin");
        admin.setEmail("admin@labflow.com");
        admin.setPasswordHash(passwordEncoder.encode("Admin@123"));
        admin.setRole(adminRole);
        admin.setActive(true);
       
        staffRepository.save(admin);

        StaffAccount receptionist = new StaffAccount();
        receptionist.setName("Riya Sharma");
        receptionist.setEmail("riya@labflow.com");
        receptionist.setPasswordHash(passwordEncoder.encode("Riya@123"));
        receptionist.setRole(receptionistRole);
        receptionist.setActive(true);
        // receptionist.setPasswordChanged(true);
        staffRepository.save(receptionist);

        log.info("Staff seeded");
    }

    // -----------------------------------------------

    private void seedPatients() {
        if (patientRepository.count() > 0) {
            log.info("Patients already seeded, skipping...");
            return;
        }

        Patient p1 = new Patient();
        p1.setName("Rahul Verma");
        p1.setMobile("9876543210");
        p1.setAge(34);
        p1.setGender(Gender.MALE);
        p1.setReferringDoctor("Dr. Mehta");
        patientRepository.save(p1);

        Patient p2 = new Patient();
        p2.setName("Sneha Patil");
        p2.setMobile("9823456781");
        p2.setAge(28);
        p2.setGender(Gender.FEMALE);
        p2.setReferringDoctor("Dr. Joshi");
        patientRepository.save(p2);

        Patient p3 = new Patient();
        p3.setName("Anil Kumar");
        p3.setMobile("9012345678");
        p3.setAge(52);
        p3.setGender(Gender.MALE);
        patientRepository.save(p3);  // no referring doctor

        log.info("Patients seeded");
    }

    // -----------------------------------------------

    private void seedTestCatalogue() {
        if (testCatalogueRepository.count() > 0) {
            log.info("Test catalogue already seeded, skipping...");
            return;
        }

        // numeric tests
        testCatalogueRepository.save(buildTest("Haemoglobin",      "HB",  "g/dL",  12.0, 17.0));    
        testCatalogueRepository.save(buildTest("Blood Glucose",    "RBS", "mg/dL", 70.0, 140.0));
        testCatalogueRepository.save(buildTest("Creatinine",       "CREAT","mg/dL", 0.6,  1.2));
        testCatalogueRepository.save(buildTest("Platelet Count",   "PLT", "lakh/µL",1.5,  4.5));
        testCatalogueRepository.save(buildTest("TSH",              "TSH", "mIU/L",  0.4,  4.0));

        // qualitative tests (no range)
        testCatalogueRepository.save(buildQualitativeTest("HIV Test",     "HIV"));
        testCatalogueRepository.save(buildQualitativeTest("Dengue NS1",   "DENG"));

        log.info("Test catalogue seeded");
    }

    // -----------------------------------------------

    // helper for numeric test
    private TestCatalogue buildTest(String name, String code,
                                    String unit, Double low, Double high) {
        TestCatalogue test = new TestCatalogue();
        test.setName(name);
        test.setCode(code);
        test.setUnit(unit);
        test.setRefRangeLow(low);
        test.setRefRangeHigh(high);
        test.setActive(true);
        return test;
    }

    // helper for qualitative test (no range)
    private TestCatalogue buildQualitativeTest(String name, String code) {
        TestCatalogue test = new TestCatalogue();
        test.setName(name);
        test.setCode(code);
        test.setUnit(null);
        test.setRefRangeLow(null);
        test.setRefRangeHigh(null);
        test.setActive(true);
        return test;
    }
}