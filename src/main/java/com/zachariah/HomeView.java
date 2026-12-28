
package com.zachariah;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Zachariah H. Njayi | Research Portfolio")
public class HomeView extends HorizontalLayout {

    private static final String BURGUNDY = "#A22128";
    private static final String RED = "#E34B43";
    private VerticalLayout content;

    public HomeView() {

        // =============================================================================================================
                                                                                              // MAIN PAGE CONFIGURATION
        setWidthFull();
        setHeight("100vh");
        setSpacing(false);
        setPadding(false);
        addClassName("portfolio-layout");

        getStyle()
                .set("overflow", "hidden")
                .set("box-sizing", "border-box");

        // =============================================================================================================
                                                                                                         // LEFT SIDEBAR
        VerticalLayout sidebar = new VerticalLayout();

        sidebar.addClassName("portfolio-sidebar");
        sidebar.setWidth("300px");
        sidebar.setMinWidth("300px");
        sidebar.setHeightFull();
        sidebar.setPadding(false);
        sidebar.setSpacing(false);

        sidebar.getStyle()
                .set("background-color", BURGUNDY)
                .set("box-sizing", "border-box")
                .set("padding", "85px 24px")
                .set("flex-shrink", "0")
                .set("overflow-y", "auto");

        // NAME / LOGO

        H2 brand = new H2("Zachariah Njayi");
        brand.addClassName("sidebar-brand");

        brand.getStyle()
                .set("color", "#FFFFFF")
                .set("font-size", "25px")
                .set("line-height", "1.35")
                .set("margin", "0 0 75px 0");

        // NAVIGATION

        sidebar.add(
                brand,
                navItem("Home", "home"),
                navItem("Education", "education"),
                navItem("Research & Publications", "research"),
                navItem("Projects", "projects"),
                navItem("Skills & Competencies", "skills"),
                navItem("Software", "software"),
                navItem("Teaching", "teaching"),
                navItem("Certifications", "certifications"),
                navItem("Awards & Honours", "awards"),
                navItem("Contact", "contact")
        );

        // =============================================================================================================
                                                                                                    // MAIN CONTENT AREA
        content = new VerticalLayout();

        content.addClassName("portfolio-content");

        content.setWidthFull();
        content.setHeightFull();
        content.setPadding(false);
        content.setSpacing(false);

        content.getStyle()
                .set("background-color", "#FFFFFF")
                .set("padding", "30px 55px")
                .set("overflow-y", "auto")
                .set("overflow-x", "hidden")
                .set("box-sizing", "border-box")
                .set("min-width", "0")
                .set("min-height", "0")
                .set("scroll-behavior", "smooth");

        // =============================================================================================================
                                                                                                         // HOME SECTION
        Div homeSection = new Div();
        homeSection.setId("home");

        H1 heading = new H1("Zachariah H. Njayi");
        heading.addClassName("main-heading");

        heading.getStyle()
                .set("font-size", "36px")
                .set("font-weight", "600")
                .set("line-height", "1.3")
                .set("color", "#171717")
                .set("margin", "0 0 12px 0");

        Span role = new Span(
                "Computer Science | Biology & Chemistry | Computational Biology"
        );
        role.addClassName("role-subtitle");

        role.getStyle()
                .set("font-size", "24px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", RED)
                .set("margin", "0");

// DECORATIVE DASH
        Div accent = decorativeDash();


        // =============================================================================================================
                                                                                                   // PROFILE PHOTOGRAPH


        Image photo = new Image(
                "/images/profile.jpeg",
                "Zachariah H. Njayi"
        );
        photo.addClassName("profile-photo");
        photo.setWidth("290px");
        photo.setHeight("320px");

        photo.getStyle()
                .set("object-fit", "cover")
                .set("object-position", "40% 20%")
                .set("display", "block")
                .set("margin-bottom", "25px")
                .set("border", "1px solid #E5E5E5")
                .set("flex-shrink", "0");

        // =============================================================================================================
                                                                                                            // BIOGRAPHY

        Paragraph bio = new Paragraph(
                "Hi there, i'm Zac. I have an interdisciplinary background at the intersection of computer science and biology," +
                        " with specialization in data science and artificial intelligence, i leverage computational methods such as machine" +
                        " learning and deep learning, as well as data science in solving real world data driven problems by " +
                        " extract meaningful insights from, and make sense of data. "

        );

        styleParagraph(bio);

        // EDUCATION HEADING
        H2 educationHeading = sectionHeading("Education.");
        educationHeading.setId("education");
        educationHeading.getStyle().set("margin-top", "55px");

        Div educationAccent = decorativeDash();

// First qualification
        H2 degree1 = new H2("1. B.Sc. in Computer Science");

        degree1.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

        Paragraph university1 = new Paragraph(
                "Islamic University of Madinah | Madinah, Saudi Arabia"
        );

        Paragraph period1 = new Paragraph(
                "February 2023 – December 2027"
        );

        Paragraph specialization1 = new Paragraph(
                "Specialization: Data Science and Artificial Intelligence"
        );

        Paragraph accreditation1 = new Paragraph(
                "ABET-accredited programme"
        );

        styleParagraph(university1);
        styleParagraph(period1);
        styleParagraph(specialization1);
        styleParagraph(accreditation1);

        university1.getStyle().set("margin", "0 0 5px 0");
        period1.getStyle().set("margin", "0 0 5px 0");
        specialization1.getStyle().set("margin", "0 0 5px 0");
        accreditation1.getStyle().set("margin", "0");

// Divider
        Div educationDivider = new Div();
        educationDivider.setWidth("100%");
        educationDivider.setHeight("1px");
        educationDivider.getStyle()
                .set("background-color", "#E5E5E5")
                .set("margin", "25px 0");

// Second qualification
        H2 degree2 = new H2("2. B.Ed. in Biology and Chemistry");

        degree2.getStyle()
                .set("font-size", "20px")
                .set("color", "#222222")
                .set("margin", "0 0 8px 0");

        Paragraph university2 = new Paragraph(
                "Mukuba University | Copperbelt, Zambia"
        );

        Paragraph period2 = new Paragraph(
                "February 2017 – December 2021"
        );

        Paragraph classification2 = new Paragraph(
                "Grade: Merit"
        );

        Paragraph activities2 = new Paragraph(
                "Activities: Mukumasa (Mukuba University Mathematics and Science Association) – Biology Tutor"
        );

        styleParagraph(university2);
        styleParagraph(period2);
        styleParagraph(classification2);
        styleParagraph(activities2);

        university2.getStyle().set("margin", "0 0 5px 0");
        period2.getStyle().set("margin", "0 0 5px 0");
        classification2.getStyle().set("margin", "0 0 5px 0");
        activities2.getStyle().set("margin", "0 0 15px 0");

// Add education content
        homeSection.add(
                heading,
                role,
                accent,
                photo,
                bio,

                // Education
                educationHeading,
                educationAccent,
                degree1,
                university1,
                period1,
                specialization1,
                accreditation1,
                educationDivider,
                degree2,
                university2,
                period2,
                classification2,
                activities2
        );

// =====================================================================================================================
                                                                                                     // RESEARCH SECTION
        Div researchSection = new Div();
        researchSection.setId("research");
        researchSection.getStyle().set("padding-top", "15px");

        H2 researchHeading = sectionHeading("Research.");

        Div researchAccent = decorativeDash();

        H2 interestLabel = new H2("Research Interests:");

        interestLabel.getStyle()
                .set("font-size", "18px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "24px 0 8px 0");

        Paragraph interests = new Paragraph(
                "Computational Genomics & Epigenomics | "
                        + "Computational Immunogenomics | "
                        + "Machine & Deep Learning for Disease Research | Systems Biology"
        );

        styleParagraph(interests);

        interests.getStyle()
                .set("margin", "0 0 22px 0");

        H2 researchFocusLabel = new H2("Research Focus:");

        researchFocusLabel.getStyle()
                .set("font-size", "16px")
                .set("color", "#222222")
                .set("margin", "0 0 12px 0");

        Paragraph researchFocus = new Paragraph(
                "My research interest lie in understanding how genetic variation and epigenetic regulation influences gene activity thereby " +
                        " and immune cells function and how they contribute to auto-immune and infectious diseases. I leverage computational genomics," +
                        " machine and deep learning approaches to investigate disease associated molecular patters, mechanisms and biological systems."
        );

        styleParagraph(researchFocus);

        researchFocus.getStyle()
                .set("margin", "0 0 15px 0");

        H2 publicationsHeading = sectionHeading("Publications.");
        publicationsHeading.getStyle().set("margin-top", "30px");

        Div publicationsAccent = decorativeDash();

        Paragraph publicationsText = new Paragraph(
                "Research manuscripts, preprints and scholarly publications "
                        + "will be listed here as they become available."
        );

        styleParagraph(publicationsText);

        publicationsText.getStyle()
                .set("margin", "0 0 30px 0");

        researchSection.add(
                researchHeading,
                researchAccent,
                interestLabel,
                interests,
                researchFocusLabel,
                researchFocus,

                // Publications
                publicationsHeading,
                publicationsAccent,
                publicationsText
        );

        // =============================================================================================================
                                                                                             // OTHER PORTFOLIO SECTIONS
        Div projectsSection =
                createSection("projects", "Projects.");

        projectsSection.getStyle()
                .set("min-height", "450px")
                .set("height", "auto")
                .set("flex-shrink", "0")
                .set("padding-bottom", "50px");


        // PROJECT 1


        H2 project1 = new H2(
                "1. Comparative Machine Learning for Protein Subcellular Localization Prediction in E. coli"
        );

        project1.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

        Paragraph project1Description = new Paragraph(
                "A comparative machine learning study investigating computational "
                        + "approaches for predicting protein subcellular localization in "
                        + "Escherichia coli."
        );

        Paragraph project1Period = new Paragraph(
                "Period: August 2026 – December 2026"
        );

        project1Period.getStyle()
                .set("font-size", "14px")
                .set("color", "#777777")
                .set("margin-top", "5px");

        styleParagraph(project1Description);



        // PROJECT 2

        Div projectDivider = new Div();

        projectDivider.getStyle()
                .set("width", "100%")
                .set("height", "1px")
                .set("background-color", "#E5E5E5")
                .set("margin", "25px 0");

        H2 project2 = new H2(
                "2. Computational Immunogenomic Analysis of HIV-Associated Immune Dysregulation in Tuberculosis"
        );

        project2.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

        Paragraph project2Description = new Paragraph(
                "A computational investigation of HIV-associated immune responses "
                        + "in tuberculosis, focusing on the identification of "
                        + "immunogenomic signatures."
        );

        styleParagraph(project2Description);
        Paragraph project2Period = new Paragraph(
                "Period: January 2027 – Present"
        );

        project2Period.getStyle()
                .set("font-size", "14px")
                .set("color", "#777777")
                .set("margin-top", "5px");

// PROJECT 3

        Div project3Divider = new Div();

        project3Divider.getStyle()
                .set("width", "100%")
                .set("height", "1px")
                .set("background-color", "#E5E5E5")
                .set("margin", "25px 0");

        H2 project3 = new H2(
                "3. Computational Analysis of Chromatin Accessibility in Immune Cells"
        );

        project3.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

        Paragraph project3Description = new Paragraph(
                "Analysing publicly available ATAC-seq datasets to investigate "
                        + "chromatin accessibility patterns across human immune-cell "
                        + "populations. The project involves identifying cell-type-specific "
                        + "accessible genomic regions, characterising enriched transcription "
                        + "factor motifs, and investigating potential regulatory relationships "
                        + "between chromatin accessibility and gene expression, with the aim "
                        + "of characterising regulatory signatures associated with immune-cell "
                        + "function and activation."
        );

        styleParagraph(project3Description);

        Paragraph project3Period = new Paragraph(
                "Period: December 2026 – Present"
        );

        project3Period.getStyle()
                .set("font-size", "14px")
                .set("color", "#777777")
                .set("margin-top", "5px");


        projectsSection.add(
                project1,
                project1Description,
                project1Period,
                projectDivider,

                project2,
                project2Description,
                project2Period,
                project3Divider,

                project3,
                project3Description,
                project3Period
        );

// =====================================================================================================================
// SKILLS & COMPETENCIES SECTION

        Div skillsSection =
                createSection("skills", "Skills & Competencies.");

        skillsSection.getStyle()
                .set("min-height", "420px")
                .set("height", "auto")
                .set("flex-shrink", "0")
                .set("padding-bottom", "45px");

// TECHNICAL SKILLS

        H2 technicalSkills = new H2("Technical Skills");

        technicalSkills.getStyle()
                .set("font-size", "18px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "24px 0 8px 0");

        Paragraph technicalSkillsText = new Paragraph(
                "Python | Java | R | SQL | NumPy | Pandas | "
                        + "Matplotlib | Scikit-learn | TensorFlow | PyTorch"
        );

// TEACHING & COMMUNICATION

        H2 teachingSkills = new H2("Teaching & Communication");

        teachingSkills.getStyle()
                .set("font-size", "18px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "24px 0 8px 0");

        Paragraph teachingSkillsText = new Paragraph(
                "Instructor | Lesson Planning and Assessment | "
                        + "Laboratory Supervision | Scientific Communication and Presentation"
        );

// PROFESSIONAL SKILLS

        H2 professionalSkills = new H2("Professional Skills");

        professionalSkills.getStyle()
                .set("font-size", "18px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "24px 0 8px 0");

        Paragraph professionalSkillsText = new Paragraph(
                "Analytical and Critical Thinking | Problem-Solving | "
                        + "Research and Independent Learning | Teamwork and Collaboration"
        );

// APPLY PARAGRAPH STYLING

        styleParagraph(technicalSkillsText);
        styleParagraph(teachingSkillsText);
        styleParagraph(professionalSkillsText);

// ADD SKILLS CONTENT

        skillsSection.add(
                technicalSkills,
                technicalSkillsText,
                teachingSkills,
                teachingSkillsText,
                professionalSkills,
                professionalSkillsText
        );


        // =============================================================================================================
                                                                                                     // SOFTWARE SECTION
        Div softwareSection =
                createSection("software", "Software.");

        softwareSection.getStyle()
                .set("min-height", "300px")
                .set("height", "auto")
                .set("flex-shrink", "0")
                .set("padding-bottom", "45px");

        // SOFTWARE TITLE

        H2 software1 = new H2(
                "1. Personal Academic Portfolio Website"
        );

        software1.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");
// DESCRIPTION

        Paragraph software1Description = new Paragraph(
                "A personal web application developed to showcase my academic "
                        + "background, research interests, projects, technical skills "
                        + "and professional profile."
        );

// TECHNOLOGIES

        Paragraph software1Technologies = new Paragraph(
                "Technologies: Java | Spring Boot | Vaadin | Maven"
        );

// DEVELOPMENT PERIOD

        Paragraph software1Period = new Paragraph(
                "Period: August 2025 – January 2027"
        );

        styleParagraph(software1Description);
        styleParagraph(software1Technologies);
        styleParagraph(software1Period);

// REDUCE SPACING

        software1Description.getStyle()
                .set("margin", "0 0 8px 0");

        software1Technologies.getStyle()
                .set("margin", "0 0 8px 0");

        software1Period.getStyle()
                .set("margin", "0");

// ADD SOFTWARE CONTENT

        softwareSection.add(
                software1,
                software1Description,
                software1Technologies,
                software1Period
        );

        // =============================================================================================================
                                                                                                     // TEACHING SECTION
        Div teachingSection =
                createSection("teaching", "Teaching.");

        teachingSection.getStyle()
                .set("min-height", "0")
                .set("height", "auto")
                .set("flex-shrink", "0")
                .set("padding-bottom", "45px");

        H2 teachingRole = new H2("1. Biology Lecturer");

        teachingRole.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

        Paragraph teachingInstitution = new Paragraph(
                "Nkumbi International College | Central Province, Zambia"
        );

        Paragraph teachingPeriod = new Paragraph(
                "April 2022 – February 2023"
        );

        Paragraph teachingDescription = new Paragraph(
                "Ensured effective delivery of Biology lessons to support student learning. "
                        + "Designed and supervised laboratory sessions, prepared equipment and materials, "
                        + "monitored student activities and provided guidance during practicals. "
                        + "Prepared and administered monthly topic assessments, maintained continuous "
                        + "assessment records, and designed examination papers and assessment tasks "
                        + "in accordance with agreed standards."
        );

        styleParagraph(teachingInstitution);
        styleParagraph(teachingPeriod);
        styleParagraph(teachingDescription);

        teachingInstitution.getStyle().set("margin", "0 0 6px 0");
        teachingPeriod.getStyle().set("margin", "0 0 8px 0");
        teachingDescription.getStyle().set("margin", "0");

        teachingSection.add(
                teachingRole,
                teachingInstitution,
                teachingPeriod,
                teachingDescription
        );

        // =============================================================================================================
                                                                                               // CERTIFICATIONS SECTION
        Div certificationsSection =
                createSection("certifications", "Certifications.");

        certificationsSection.getStyle()
                .set("min-height", "0")
                .set("height", "auto")
                .set("flex-shrink", "0")
                .set("padding-bottom", "45px");

// PYTHON PROGRAMMING
        H2 pythonCertificate = new H2(
                "1. Introduction to Scripting in Python"
        );

        pythonCertificate.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

        Paragraph pythonProvider = new Paragraph(
                "Rice University | Coursera"
        );

        Paragraph pythonDate = new Paragraph(
                "July 2025"
        );

        Paragraph pythonDetails = new Paragraph(
                "Python Programming Essentials | Python Data Presentation | "
                        + "Python Data Analysis"
        );

        styleParagraph(pythonProvider);
        styleParagraph(pythonDate);
        styleParagraph(pythonDetails);


// MATHEMATICS FOR MACHINE LEARNING
        Div certificateDivider = new Div();

        certificateDivider.getStyle()
                .set("width", "100%")
                .set("height", "1px")
                .set("background-color", "#E5E5E5")
                .set("margin", "20px 0");

        H2 mathematicsCertificate = new H2(
                "2. Mathematics for Machine Learning and Data Science"
        );

        mathematicsCertificate.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

        Paragraph mathematicsProvider = new Paragraph(
                "DeepLearning.AI | Coursera"
        );

        Paragraph mathematicsDate = new Paragraph(
                "July 2025"
        );

        Paragraph mathematicsDetails = new Paragraph(
                "Linear Algebra for Machine Learning and Data Science | "
                        + "Calculus for Machine Learning and Data Science"
        );

        styleParagraph(mathematicsProvider);
        styleParagraph(mathematicsDate);
        styleParagraph(mathematicsDetails);


// BIOINFORMATICS

        Div bioinformaticsDivider = new Div();

        bioinformaticsDivider.getStyle()
                .set("width", "100%")
                .set("height", "1px")
                .set("background-color", "#E5E5E5")
                .set("margin", "20px 0");

        H2 bioinformaticsCertificate = new H2(
                "3. Fundamental Skills in Bioinformatics"
        );

        bioinformaticsCertificate.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

        Paragraph bioinformaticsProvider = new Paragraph(
                "King Abdullah University of Science and Technology (KAUST) | Coursera"
        );

        Paragraph bioinformaticsDate = new Paragraph(
                "December 2024"
        );

        styleParagraph(bioinformaticsProvider);
        styleParagraph(bioinformaticsDate);


// ADD CERTIFICATIONS
        certificationsSection.add(
                pythonCertificate,
                pythonProvider,
                pythonDate,
                pythonDetails,

                certificateDivider,

                mathematicsCertificate,
                mathematicsProvider,
                mathematicsDate,
                mathematicsDetails,

                bioinformaticsDivider,

                bioinformaticsCertificate,
                bioinformaticsProvider,
                bioinformaticsDate
        );

        // =============================================================================================================
                                                                                             // AWARDS & HONOURS SECTION
        Div awardsSection =
                createSection("awards", "Awards & Honours.");

        awardsSection.getStyle()
                .set("min-height", "0")
                .set("height", "auto")
                .set("flex-shrink", "0")
                .set("padding-bottom", "45px");

// AWARD TITLE

        H2 scholarshipTitle = new H2(
                "1. Islamic University of Madinah Scholarship"
        );

        scholarshipTitle.getStyle()
                .set("font-size", "19px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "20px 0 8px 0");

// ISSUING ORGANISATION

        Paragraph scholarshipIssuer = new Paragraph(
                "Issued by the Saudi Arabian Government"
        );

// DATE

        Paragraph scholarshipDate = new Paragraph(
                "February 2023"
        );

// DESCRIPTION

        Paragraph scholarshipDescription = new Paragraph(
                "A full scholarship funded by the Saudi Arabian Government "
                        + "for academic excellence in the scientific and "
                        + "engineering disciplines."
        );

        styleParagraph(scholarshipIssuer);
        styleParagraph(scholarshipDate);
        styleParagraph(scholarshipDescription);

        scholarshipIssuer.getStyle()
                .set("margin", "0 0 5px 0");

        scholarshipDate.getStyle()
                .set("margin", "0 0 8px 0");

        scholarshipDescription.getStyle()
                .set("margin", "0");

// ADD AWARD CONTENT

        awardsSection.add(
                scholarshipTitle,
                scholarshipIssuer,
                scholarshipDate,
                scholarshipDescription
        );

        // =============================================================================================================
                                                                                                      // CONTACT SECTION
        Div contactSection =
                createSection("contact", "Contact.");

        contactSection.getStyle()
                .set("min-height", "0")
                .set("height", "auto")
                .set("flex-shrink", "0")
                .set("padding-bottom", "50px");

        H2 contactHeading = new H2("Get in Touch");

        contactHeading.getStyle()
                .set("font-size", "18px")
                .set("font-weight", "600")
                .set("line-height", "1.4")
                .set("color", "#222222")
                .set("margin", "24px 0 8px 0");

        Paragraph email = new Paragraph(
                "Email: zachariahnjayi@gmail.com"
        );

        Paragraph phone = new Paragraph(
                "Phone: +966 56 238 5130 | +260 96 449 4277"
        );

        Paragraph location = new Paragraph(
                "Location: Madinah, Saudi Arabia"
        );

        Anchor linkedIn = new Anchor(
                "https://www.linkedin.com/in/zachariah-h-njayi-528685228/",
                "LinkedIn"
        );

        Anchor github = new Anchor(
                "https://github.com/zac-data-lab",
                "GitHub"
        );

        Anchor facebook = new Anchor(
                "https://www.facebook.com/zecahriah.ndiaye",
                "Facebook"
        );

        Anchor cvLink = new Anchor(
                "/files/Zachariah_Njayi_CV.pdf",
                "CV"
        );

        cvLink.getElement().setAttribute("download", true);

        for (Anchor link : new Anchor[]{linkedIn, github, facebook, cvLink}) {
            link.getStyle()
                    .set("color", "#C95750")
                    .set("font-weight", "600")
                    .set("text-decoration", "none")
                    .set("transition", "color 0.25s ease, opacity 0.25s ease");

            link.addClassName("contact-link");
        }

        linkedIn.setTarget("_blank");
        github.setTarget("_blank");
        facebook.setTarget("_blank");

        HorizontalLayout socialLinks = new HorizontalLayout(
                linkedIn, github, facebook, cvLink
        );
        socialLinks.addClassName("social-links");

        socialLinks.setSpacing(true);
        socialLinks.getStyle().set("gap", "24px");

        styleParagraph(email);
        styleParagraph(phone);
        styleParagraph(location);

        email.getStyle().set("margin", "0 0 8px 0");
        phone.getStyle().set("margin", "0 0 8px 0");
        location.getStyle().set("margin", "0");

        contactSection.add(
                contactHeading,
                email,
                phone,
                location,
                socialLinks
        );

        // ADD ALL CONTENT


        content.add(
                homeSection,
                researchSection,
                projectsSection,
                skillsSection,
                softwareSection,
                teachingSection,
                certificationsSection,
                awardsSection,
                contactSection
        );

        // =============================================================================================================
                                                                                                    // FINAL PAGE LAYOUT


        add(sidebar, content);

        setFlexGrow(1, content);
    }

    // SIDEBAR NAVIGATION
    private Anchor navItem(String label, String target) {

        Anchor item = new Anchor("#" + target, label);

        item.getStyle()
                .set("display", "block")
                .set("width", "100%")
                .set("box-sizing", "border-box")
                .set("font-family", "'Lato', Arial, sans-serif")
                .set("color", "#FFFFFF")
                .set("font-size", "18px")
                .set("font-weight", "700")
                .set("padding", "12px 0")
                .set("text-decoration", "none")
                .set("cursor", "pointer");

        item.addClassName("sidebar-link");

        return item;
    }

    // SECTION HEADING


    private H2 sectionHeading(String title) {

        H2 heading = new H2(title);

        heading.getStyle()
                .set("color", RED)
                .set("font-size", "25px")
                .set("font-weight", "600")
                .set("line-height", "1.3")
                .set("margin", "0 0 10px 0");

        return heading;
    }


    // RED DECORATIVE DASH
    private Div decorativeDash() {

        Div dash = new Div();

        dash.setWidth("74px");
        dash.setHeight("12px");

        dash.getStyle()
                .set("background-color", "#ED2024")
                .set("border-radius", "6px")
                .set("margin", "25px 0");

        return dash;
    }


    // CREATE ADDITIONAL SECTIONS


    private Div createSection(String id, String title) {

        Div section = new Div();

        section.setId(id);

        section.getStyle()
                .set("width", "100%")
                .set("min-height", "0")
                .set("padding-top", "15px")
                .set("box-sizing", "border-box");

        H2 heading = sectionHeading(title);

        Div accent = decorativeDash();

        section.add(heading, accent);

        return section;
    }

    // PARAGRAPH STYLE


    private void styleParagraph(Paragraph paragraph) {

        paragraph.getStyle()
                .set("font-size", "15px")
                .set("line-height", "1.8")
                .set("color", "#292929")
                .set("max-width", "1100px");
    }
}
