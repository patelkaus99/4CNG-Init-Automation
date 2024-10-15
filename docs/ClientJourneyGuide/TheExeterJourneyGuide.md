# **The Exeter Client Journey Guideline:**

- In order to update/add/delete data files for The Exeter journeys, you can navigate to the JSON data files in folder "**journey**" (path:"**_src/test/resources/data/journey/exeter_**") and update based on the described formats.
- Before running the script, make sure that the data file name for journeys have been added to the **_clientjourney_smoke_Exeter.feature_** file (path: "**_src/test/resources/features/clientjourney/smoketest/clientjourney_smoke_Exeter.feature_**")
- Name and Email address of Primary, Partner, Dependants are generated randomly
- Before running the script for regression test Exeter journey, make sure that the account of Exeter provider user is created, follow the details below:
  ```bash
    "email": "exeterprovideradmin@test.com",
    "password": "Secret123!",
    "firstName": "exeterProvider",
    "lastName": "Admin"
  ```

### 1. The Exeter - Answer for Exeter questions format:
- **Note:** Answer for Exeter questions must be **added** to **each applicant** details
  - New MORI:
  ```bash
    "exeterQuestion": {
        "smoke":               #(Yes/No)
      }
  ```
  - New FMU:
  ```bash
    "exeterQuestion": {
        "smoke":                            #(Yes/No)
        "diabetes":                         #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "diabetesNote":                     #Full diabetes's note
        "tumourOrCancer":                   #(Yes/No)  .If this option is "Yes", "tumourOrCancerNote" below must be added, otherwise it can be left blank as "".
        "tumourOrCancerNote":               #Full tumour or cancer note
        "heartProblem":                     #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
        "heartProblemNote":                 #Full heart problem note
        "strokeOrTIA":                      #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
        "strokeOrTIANote":                  #Full stroke or TIA note
        "circulationProblems":              #(Yes/No)  .If this option is "Yes", "circulationProblemsNote" below must be added, otherwise it can be left blank as "".
        "circulationProblemsNote":          #Full circulation problems note
        "surgeryBoneOrJoint":               #(Yes/No)  .If this option is "Yes", "surgeryBoneOrJointNote" below must be added, otherwise it can be left blank as "".
        "surgeryBoneOrJointNote":           #Full surgery bone or joint note
        "hivHepatitisBOrC":                 #(Yes/No)  .If this option is "Yes", "hivHepatitisBOrCNote" below must be added, otherwise it can be left blank as "".
        "hivHepatitisBOrCNote":             #Full HIV, hepatitis B or C note
        "multipleSclerosisOrEpilepsy":      #(Yes/No)  .If this option is "Yes", "multipleSclerosisOrEpilepsyNote" below must be added, otherwise it can be left blank as "".
        "multipleSclerosisOrEpilepsyNote":  #Full multiple sclerosis or epilepsy note
        "stomachIntestineLiverGallBladderOrBowel":     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "stomachIntestineLiverGallBladderOrBowelNote": #Full stomach, intestine, liver, gall bladder or bowel note
        "likeMentalHealthCover1":           #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress1" below must be added, otherwise it can be removed.
        "anxietyDepressionStress1":         #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress1Note" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStress1Note":     #Full anxiety, depression, stress note
        "migraines":                        #(Yes/No)  .If this option is "Yes", "migrainesNote" below must be added, otherwise it can be left blank as "".
        "migrainesNote":                    #Full migraines note
        "nervePainMuscleBoneOrJoint":       #(Yes/No)  .If this option is "Yes", "nervePainMuscleBoneOrJointNote" below must be added, otherwise it can be left blank as "".
        "nervePainMuscleBoneOrJointNote"    #Full nerve pain, muscle bone or joint note
        "highBloodPressure":                #(Yes/No)  .If this option is "Yes", "highBloodPressureNote" below must be added, otherwise it can be left blank as "".
        "highBloodPressureNote":            #Full high blood pressure note
        "kidneyBladderOrUrinary":           #(Yes/No)  .If this option is "Yes", "kidneyBladderOrUrinaryNote" below must be added, otherwise it can be left blank as "".
        "kidneyBladderOrUrinaryNote":       #Full kidney bladder or urinary note
        "asthmaBronchitisOrRespiratoryProblems":      #(Yes/No)  .If this option is "Yes", "asthmaBronchitisOrRespiratoryProblemsNote" below must be added, otherwise it can be left blank as "".
        "asthmaBronchitisOrRespiratoryProblemsNote":  #Full asthma, bronchitis or respiratory problems note
        "skinDisease":                      #(Yes/No)  .If this option is "Yes", "skinDiseaseNote" below must be added, otherwise it can be left blank as "".
        "skinDiseaseNote":                  #Full skin disease note
        "eyesEarsNoseThroat":               #(Yes/No)  .If this option is "Yes", "eyesEarsNoseThroatNote" below must be added, otherwise it can be left blank as "".
        "eyesEarsNoseThroatNote":           #Full eyes, ears, nose, throat note
        "hormonalProblems":                 #(Yes/No)  .If this option is "Yes", "hormonalProblemsNote" below must be added, otherwise it can be left blank as "".
        "hormonalProblemsNote":             #Full hormonal problems note
        "bloodDisorders":                   #(Yes/No)  .If this option is "Yes", "bloodDisordersNote" below must be added, otherwise it can be left blank as "".
        "bloodDisordersNote":               #Full blood disorders note
        "hernia":                           #(Yes/No)  .If this option is "Yes", "herniaNote" below must be added, otherwise it can be left blank as "".
        "herniaNote":                       #Full hernia note
        "prostateConditionsOrGynaecologicalDisorder":     #(Yes/No)  .If this option is "Yes", "prostateConditionsOrGynaecologicalDisorderNote" below must be added, otherwise it can be left blank as "".
        "prostateConditionsOrGynaecologicalDisorderNote": #Full prostate conditions/gynaecological disorder note
        "likeMentalHealthCover2":           #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress2" below must be added, otherwise it can be removed.
        "anxietyDepressionStress2":         #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress2Note" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStress2Note":     #Full anxiety, depression, stress note
        "anyMedicalConditionsReceiveTreatment":     #(Yes/No)  .If this option is "Yes", "anyMedicalConditionsReceiveTreatmentNote" below must be added, otherwise it can be left blank as "".
        "anyMedicalConditionsReceiveTreatmentNote": #Full any medical conditions receive treatment note
        "beAdvisedToTakeMedicine":          #(Yes/No)  .If this option is "Yes", "beAdvisedToTakeMedicineNote" below must be added, otherwise it can be left blank as "".
        "beAdvisedToTakeMedicineNote":      #Full any advised to take medicine note
      }
  ```
  - Switch MORI:
  ```bash
    "exeterQuestion": {
        "smoke":                                    #(Yes/No)
        "consultationsInvestigationsSymptoms":      #(Yes/No)
        "consultationsInvestigationsTreatment":     #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsTreatmentNote" below must be added, otherwise it can be left blank as "".
        "consultationsInvestigationsTreatmentNote": #Consultations, investigations or treatment planned in next 12 months note
        "heartProblem":                 #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
        "heartProblemNote":             #Full heart problem note
        "cancer":                       #(Yes/No)  .If this option is "Yes", "cancerNote" below must be added, otherwise it can be left blank as "".
        "cancerNote":                   #Full cancer note
        "strokeOrTIA":                  #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
        "strokeOrTIANote":              #Full stroke or TIA note
        "mentalHealthCover":            #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress" below must be added, otherwise it can be removed.
        "anxietyDepressionStress":      #(Yes/No)  .If this option is "Yes", "anxietyDepressionStressNote" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStressNote":  #Full anxiety, depression, stress note
        "jointReplacement":             #(Yes/No)  .If this option is "Yes", "jointReplacementNote" below must be added, otherwise it can be left blank as "".
        "jointReplacementNote":         #Full joint replacement note
        "diabetes":                     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "diabetesNote":                 #Full diabetes note
      }
  ```
  - Switch FMU:
  ```bash
    "exeterQuestion": {
        "smoke":                                    #(Yes/No)
        "consultationsInvestigationsTreatment":     #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsTreatmentNote" below must be added, otherwise it can be left blank as "".
        "consultationsInvestigationsTreatmentNote": #Consultations, investigations or treatment planned in next 12 months note
        "consultationsInvestigationsSymptoms":      #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsSymptomsNote" below must be added, otherwise it can be left blank as "".
        "consultationsInvestigationsSymptomsNote":  #Consultations, investigations, symptoms in last 12 months note
        "heartProblem":                 #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
        "heartProblemNote":             #Full heart problem note
        "cancer":                       #(Yes/No)  .If this option is "Yes", "cancerNote" below must be added, otherwise it can be left blank as "".
        "cancerNote":                   #Full cancer note
        "strokeOrTIA":                  #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
        "strokeOrTIANote":              #Full stroke or TIA note
        "mentalHealthCover":            #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress" below must be added, otherwise it can be removed.
        "anxietyDepressionStress":      #(Yes/No)  .If this option is "Yes", "anxietyDepressionStressNote" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStressNote":  #Full anxiety, depression, stress note
        "jointReplacement":             #(Yes/No)  .If this option is "Yes", "jointReplacementNote" below must be added, otherwise it can be left blank as "".
        "jointReplacementNote":         #Full joint replacement note
        "diabetes":                     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "diabetesNote":                 #Full diabetes note
      }
  ```
### 2. The Exeter - New MORI format:
- **Tag:** @smoke-new-mori-exeter
  ```bash
  {
    "postcode":             #Client's postcode 
    "primary": {
      "primaryDetails": {
        "leadType":         #"PMI"
        "leadSource":       #Primary's source ("Internal"/"External"/"Staff Referral"/"Refer-a-friend"/"Existing Client")
        "genderAtBirth":    #Primary's gender at birth ("Male"/"Female")
        "title":            #Primary's title
        "phoneNumber":      #Primary's phone number
        "dateOfBirth":      #Primary's date of birth (dd/MM/yyyy)
        "occupation":       #Primary's occupation ("Other"/"Student (Full Time)"/"Doctor"/"Doctor - Retired"/"Medical Practitioner - GP"/"Medical Practitioner - surgeon"/"Dentist"/"Dentist - Retired"/"Dental Assistant"/"Dental Hygienist")
      },
      "otherPhoneNumbers": {
        "mobile":           #String of primary's mobile phone number (ex: "07876413245, +447876413245")
        "home":             #String of primary's home phone number (ex: "07876413245, +447876413245")
        "work":             #String of primary's work phone number (ex: "07876413245, +447876413245")
        "reception":        #String of primary's reception phone number (ex: "07876413245, +447876413245")
        "other":            #String of primary's other phone number (ex: "07876413245, +447876413245")
      },
      "otherQuestions": {
        "ukResident":           #(Yes/No)
        "gpRegister":           #(Yes/No)
        "visaApplication":      #(Yes/No)
        "tobaccoProduct":       #(Yes/No)
        "sportParticipating":   #(Yes/No)
      },
      "axaQuestions": {
        "heartCondition":       #(Yes/No)
        "stroke":               #(Yes/No)
        "cancer":               #(Yes/No)
        "diabetes":             #(Yes/No)
        "mentalIllness":        #(Yes/No)
      },
      "vitalityQuestions": {
        "anyoneBeInsuredLast3Years": #(Yes/No). If "anyoneBeInsuredLast3Years" is "No", questions below can be left blank as "", else if it's "Yes", all questions must have specific answers. 
        "cancer":              #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "heartCondition":      #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "prostate":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "diabetes":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "mentalHealth":        #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "backPain":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "arthritis":           #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "admissionToHospital": #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "otherCondition":      #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
      },
      "claimHistory": { #If client has current policy, follow format for claim history as Switch journey.
      },
      "medicalNote": {
        "medicalCondition":    #Primary's last/current medical condition. This can be left blank as "" when primary don't have medical notes.
        "medicalNotes":        #Primary's medical note
      },
      "exeterQuestion": {
        "smoke":               #(Yes/No)
      }
    },
    "partner": {        #Partner details and questions. Follow format below if client has partner. (section 5)     
    },
    "dependant": [      #Dependant details and questions. Follow format below if client has dependant. (section 6)     
    ],
    "currentPolicy": {  #If client has current policy, follow format for current policy as Switch journey.
    },
    "affordableMonthlyBudget":  # Affordable monthly budget (amount of money)
    "startDate":                #("Current"/"Future")
    "configureQuotes":{ #Configuration quote details. Follow format below if you want to configure quote. (section 7)
    },
    "editQuote":{       #Edit quote details. Follow format below if you want to edit quote. (section 8)
    },
    "paymentDetail": {
      "personalAccount":      #(Yes/No).   If this option is "Yes", all third party payer details below can be left blank as "".
      "payerAccountType":     #Payer's account type ("Sole"/"Joint"/"Company")
      "payerCompany":         #Payer's company name - can be left blank as "" if Account type is not "Company"
      "payerFirstName":       #Payer's first name
      "payerLastName":        #Payer's last name
      "payerMiddleNames":     #Payer's middle name
      "payerDateOfBirth":     #Payer's date of birth (dd/MM/yyyy)
      "payerGenderAtBirth":   #Payer's gender at birth (Male/Female)
      "payerTitle":           #Payer's title
      "payerPhoneNumber":     #Payer's phone number
      "payerEmailAddress":    #Payer's email address
      "payerPostcode":        #Payer's postcode
    },
    "directDebitGuaranteeDetail": {
      "declarationAgreedBy":  #Declaration agreer name
      "declarationAgreeDate": #("Past"/"Current"/"Future")
      "preferredPaymentDay":  #Preferred payment day
      "nameOnAccount":        #Name on account
      "accountNumber":        #Account number
      "sortCode":             #Sort code of account
    },
    #Accept/Decline policy after onboarding successful (Only regression tests)
    "acceptOrRejectPolicy": {
      "status":               #Accept/Decline
      "declineReason":        #Reason for declining policy
    }
  }
  ```

### 3. The Exeter Journey - New FMU format:
- **Tag:** @smoke-new-fmu-exeter
  ```bash
  {
    "postcode":             #Client's postcode 
    "primary": {
      "primaryDetails": {
        "leadType":         #"PMI"
        "leadSource":       #Primary's source ("Internal"/"External"/"Staff Referral"/"Refer-a-friend"/"Existing Client")
        "genderAtBirth":    #Primary's gender at birth ("Male"/"Female")
        "title":            #Primary's title
        "phoneNumber":      #Primary's phone number
        "dateOfBirth":      #Primary's date of birth (dd/MM/yyyy)
        "occupation":       #Primary's occupation ("Other"/"Student (Full Time)"/"Doctor"/"Doctor - Retired"/"Medical Practitioner - GP"/"Medical Practitioner - surgeon"/"Dentist"/"Dentist - Retired"/"Dental Assistant"/"Dental Hygienist")
      },
      "otherPhoneNumbers": {
        "mobile":           #String of primary's mobile phone number (ex: "07876413245, +447876413245")
        "home":             #String of primary's home phone number (ex: "07876413245, +447876413245")
        "work":             #String of primary's work phone number (ex: "07876413245, +447876413245")
        "reception":        #String of primary's reception phone number (ex: "07876413245, +447876413245")
        "other":            #String of primary's other phone number (ex: "07876413245, +447876413245")
      },
      "otherQuestions": {
        "ukResident":           #(Yes/No)
        "gpRegister":           #(Yes/No)
        "visaApplication":      #(Yes/No)
        "tobaccoProduct":       #(Yes/No)
        "sportParticipating":   #(Yes/No)
      },
      "axaQuestions": {
        "heartCondition":       #(Yes/No)
        "stroke":               #(Yes/No)
        "cancer":               #(Yes/No)
        "diabetes":             #(Yes/No)
        "mentalIllness":        #(Yes/No)
      },
      "vitalityQuestions": {
        "anyoneBeInsuredLast3Years": #(Yes/No). If "anyoneBeInsuredLast3Years" is "No", questions below can be left blank as "", else if it's "Yes", all questions must have specific answers. 
        "cancer":              #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "heartCondition":      #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "prostate":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "diabetes":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "mentalHealth":        #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "backPain":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "arthritis":           #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "admissionToHospital": #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "otherCondition":      #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
      },
      "claimHistory": { #If client has current policy, follow format for claim history as Switch journey.
      },
      "medicalNote": {
        "medicalCondition":    #Primary's last/current medical condition. This can be left blank as "" when primary don't have medical notes.
        "medicalNotes":        #Primary's medical note
      },
      "exeterQuestion": {
        "smoke":                            #(Yes/No)
        "diabetes":                         #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "diabetesNote":                     #Full diabetes's note
        "tumourOrCancer":                   #(Yes/No)  .If this option is "Yes", "tumourOrCancerNote" below must be added, otherwise it can be left blank as "".
        "tumourOrCancerNote":               #Full tumour or cancer note
        "heartProblem":                     #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
        "heartProblemNote":                 #Full heart problem note
        "strokeOrTIA":                      #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
        "strokeOrTIANote":                  #Full stroke or TIA note
        "circulationProblems":              #(Yes/No)  .If this option is "Yes", "circulationProblemsNote" below must be added, otherwise it can be left blank as "".
        "circulationProblemsNote":          #Full circulation problems note
        "surgeryBoneOrJoint":               #(Yes/No)  .If this option is "Yes", "surgeryBoneOrJointNote" below must be added, otherwise it can be left blank as "".
        "surgeryBoneOrJointNote":           #Full surgery bone or joint note
        "hivHepatitisBOrC":                 #(Yes/No)  .If this option is "Yes", "hivHepatitisBOrCNote" below must be added, otherwise it can be left blank as "".
        "hivHepatitisBOrCNote":             #Full HIV, hepatitis B or C note
        "multipleSclerosisOrEpilepsy":      #(Yes/No)  .If this option is "Yes", "multipleSclerosisOrEpilepsyNote" below must be added, otherwise it can be left blank as "".
        "multipleSclerosisOrEpilepsyNote":  #Full multiple sclerosis or epilepsy note
        "stomachIntestineLiverGallBladderOrBowel":     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "stomachIntestineLiverGallBladderOrBowelNote": #Full stomach, intestine, liver, gall bladder or bowel note
        "likeMentalHealthCover1":           #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress1" below must be added, otherwise it can be removed.
        "anxietyDepressionStress1":         #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress1Note" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStress1Note":     #Full anxiety, depression, stress note
        "migraines":                        #(Yes/No)  .If this option is "Yes", "migrainesNote" below must be added, otherwise it can be left blank as "".
        "migrainesNote":                    #Full migraines note
        "nervePainMuscleBoneOrJoint":       #(Yes/No)  .If this option is "Yes", "nervePainMuscleBoneOrJointNote" below must be added, otherwise it can be left blank as "".
        "nervePainMuscleBoneOrJointNote"    #Full nerve pain, muscle bone or joint note
        "highBloodPressure":                #(Yes/No)  .If this option is "Yes", "highBloodPressureNote" below must be added, otherwise it can be left blank as "".
        "highBloodPressureNote":            #Full high blood pressure note
        "kidneyBladderOrUrinary":           #(Yes/No)  .If this option is "Yes", "kidneyBladderOrUrinaryNote" below must be added, otherwise it can be left blank as "".
        "kidneyBladderOrUrinaryNote":       #Full kidney bladder or urinary note
        "asthmaBronchitisOrRespiratoryProblems":      #(Yes/No)  .If this option is "Yes", "asthmaBronchitisOrRespiratoryProblemsNote" below must be added, otherwise it can be left blank as "".
        "asthmaBronchitisOrRespiratoryProblemsNote":  #Full asthma, bronchitis or respiratory problems note
        "skinDisease":                      #(Yes/No)  .If this option is "Yes", "skinDiseaseNote" below must be added, otherwise it can be left blank as "".
        "skinDiseaseNote":                  #Full skin disease note
        "eyesEarsNoseThroat":               #(Yes/No)  .If this option is "Yes", "eyesEarsNoseThroatNote" below must be added, otherwise it can be left blank as "".
        "eyesEarsNoseThroatNote":           #Full eyes, ears, nose, throat note
        "hormonalProblems":                 #(Yes/No)  .If this option is "Yes", "hormonalProblemsNote" below must be added, otherwise it can be left blank as "".
        "hormonalProblemsNote":             #Full hormonal problems note
        "bloodDisorders":                   #(Yes/No)  .If this option is "Yes", "bloodDisordersNote" below must be added, otherwise it can be left blank as "".
        "bloodDisordersNote":               #Full blood disorders note
        "hernia":                           #(Yes/No)  .If this option is "Yes", "herniaNote" below must be added, otherwise it can be left blank as "".
        "herniaNote":                       #Full hernia note
        "prostateConditionsOrGynaecologicalDisorder":     #(Yes/No)  .If this option is "Yes", "prostateConditionsOrGynaecologicalDisorderNote" below must be added, otherwise it can be left blank as "".
        "prostateConditionsOrGynaecologicalDisorderNote": #Full prostate conditions/gynaecological disorder note
        "likeMentalHealthCover2":           #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress2" below must be added, otherwise it can be removed.
        "anxietyDepressionStress2":         #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress2Note" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStress2Note":     #Full anxiety, depression, stress note
        "anyMedicalConditionsReceiveTreatment":     #(Yes/No)  .If this option is "Yes", "anyMedicalConditionsReceiveTreatmentNote" below must be added, otherwise it can be left blank as "".
        "anyMedicalConditionsReceiveTreatmentNote": #Full any medical conditions receive treatment note
        "beAdvisedToTakeMedicine":          #(Yes/No)  .If this option is "Yes", "beAdvisedToTakeMedicineNote" below must be added, otherwise it can be left blank as "".
        "beAdvisedToTakeMedicineNote":      #Full any advised to take medicine note
      }
    },
    "partner": {        #Partner details and questions. Follow format below if client has partner. (section 5)     
    },
    "dependant": [      #Dependant details and questions. Follow format below if client has dependant. (section 6)     
    ],
    "currentPolicy": {  #If client has current policy, follow format for current policy as Switch journey.
    },
    "affordableMonthlyBudget":  # Affordable monthly budget (amount of money)
    "startDate":                #("Current"/"Future")
    "configureQuotes":{ #Configuration quote details. Follow format below if you want to configure quote. (section 7)
    },
    "editQuote":{       #Edit quote details. Follow format below if you want to edit quote. (section 8)
    },
    "paymentDetail": {
      "personalAccount":      #(Yes/No).   If this option is "Yes", all third party payer details below can be left blank as "".
      "payerAccountType":     #Payer's account type ("Sole"/"Joint"/"Company")
      "payerCompany":         #Payer's company name - can be left blank as "" if Account type is not "Company"
      "payerFirstName":       #Payer's first name
      "payerLastName":        #Payer's last name
      "payerMiddleNames":     #Payer's middle name
      "payerDateOfBirth":     #Payer's date of birth (dd/MM/yyyy)
      "payerGenderAtBirth":   #Payer's gender at birth (Male/Female)
      "payerTitle":           #Payer's title
      "payerPhoneNumber":     #Payer's phone number
      "payerEmailAddress":    #Payer's email address
      "payerPostcode":        #Payer's postcode
    },
    "directDebitGuaranteeDetail": {
      "declarationAgreedBy":  #Declaration agreer name
      "declarationAgreeDate": #("Past"/"Current"/"Future")
      "preferredPaymentDay":  #Preferred payment day
      "nameOnAccount":        #Name on account
      "accountNumber":        #Account number
      "sortCode":             #Sort code of account
    },
    #Accept/Decline policy after onboarding successful (Only regression tests)
    "acceptOrRejectPolicy": {
      "status":               #Accept/Decline
      "declineReason":        #Reason for declining policy
    }
  }
  ```

### 4. The Exeter - Switch MORI/FMU format:
- **Tag:** @smoke-switch-mori-exeter / @smoke-switch-fmu-exeter
  ```bash
  {
    "postcode":             #Client's postcode
    "primary": {
      "primaryDetails": {
        "leadType":         #"PMI"
        "leadSource":       #Primary's source ("Internal"/"External"/"Staff Referral"/"Refer-a-friend"/"Existing Client")
        "genderAtBirth":    #Primary's gender at birth ("Male"/"Female")
        "title":            #Primary's title
        "phoneNumber":      #Primary's phone number
        "dateOfBirth":      #Primary's date of birth (dd/MM/yyyy)
        "occupation":       #Primary's occupation ("Other"/"Student (Full Time)"/"Doctor"/"Doctor - Retired"/"Medical Practitioner - GP"/"Medical Practitioner - surgeon"/"Dentist"/"Dentist - Retired"/"Dental Assistant"/"Dental Hygienist")
      },
      "otherPhoneNumbers": {
        "mobile":           #String of primary's mobile phone number (ex: "07876413245, +447876413245")
        "home":             #String of primary's home phone number (ex: "07876413245, +447876413245")
        "work":             #String of primary's work phone number (ex: "07876413245, +447876413245")
        "reception":        #String of primary's reception phone number (ex: "07876413245, +447876413245")
        "other":            #String of primary's other phone number (ex: "07876413245, +447876413245")
      },
      "otherQuestions": {
        "ukResident":           #(Yes/No)
        "gpRegister":           #(Yes/No)
        "visaApplication":      #(Yes/No)
        "tobaccoProduct":       #(Yes/No)
        "sportParticipating":   #(Yes/No)
      },
      "axaQuestions": {
        "heartCondition":       #(Yes/No)
        "stroke":               #(Yes/No)
        "cancer":               #(Yes/No)
        "diabetes":             #(Yes/No)
        "mentalIllness":        #(Yes/No)
      },
      "vitalityQuestions": {
        "anyoneBeInsuredLast3Years": #(Yes/No). If "anyoneBeInsuredLast3Years" is "Yes", the questions below must not be left blank as ""
        "cancer":              #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "heartCondition":      #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "prostate":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "diabetes":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "mentalHealth":        #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "backPain":            #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "arthritis":           #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "admissionToHospital": #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
        "otherCondition":      #(Treatment is expected, anticipated or planned/Within the last year/Between one year and three years ago/Not in the last three years)
      },
      "claimHistory": { 
        "yearsCovered":       #(0 years/1 year/2 years/3 years/4 years/5 years/6 years/7 years/8 years/9 years/10 years/11 years/12 years/13 years/14 years/15 years)
        "claimsLast5Years":   #(None/1 claim/2 claims/3+ claims)
        "dateOfLastClaim":    #(Within 12 months/Within 2 years/Within 3 years/Within 4 years/Within 5 years/5+ years ago)
      },
      "medicalNote": {
        "medicalCondition":    #Primary's last/current medical condition. This can be left blank as "" when primary don't have medical notes.
        "medicalNotes":        #Primary's medical note    
      },
      "exeterQuestion": {
        "smoke":                                    #(Yes/No)
        "consultationsInvestigationsTreatment":     #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsTreatmentNote" below must be added, otherwise it can be left blank as "".
        "consultationsInvestigationsTreatmentNote": #Consultations, investigations or treatment planned in next 12 months note
        "consultationsInvestigationsSymptoms":      #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsSymptomsNote" below must be added, otherwise it can be left blank as "".
        "consultationsInvestigationsSymptomsNote":  #Consultations, investigations, symptoms in last 12 months note
        "heartProblem":                 #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
        "heartProblemNote":             #Full heart problem note
        "cancer":                       #(Yes/No)  .If this option is "Yes", "cancerNote" below must be added, otherwise it can be left blank as "".
        "cancerNote":                   #Full cancer note
        "strokeOrTIA":                  #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
        "strokeOrTIANote":              #Full stroke or TIA note
        "mentalHealthCover":            #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress" below must be added, otherwise it can be removed.
        "anxietyDepressionStress":      #(Yes/No)  .If this option is "Yes", "anxietyDepressionStressNote" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStressNote":  #Full anxiety, depression, stress note
        "jointReplacement":             #(Yes/No)  .If this option is "Yes", "jointReplacementNote" below must be added, otherwise it can be left blank as "".
        "jointReplacementNote":         #Full joint replacement note
        "diabetes":                     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "diabetesNote":                 #Full diabetes note
      }
    },
    "partner": {        #Partner details and questions. Follow format below if client has partner. (section 5)     
    },
    "dependant": [      #Dependant details and questions. Follow format below if client has dependant. (section 6)    
    ],
    "currentPolicy": {
      "underwritingType":             #Current insurer underwriting type ("Moratorium"/"FMU"/"Don't know"/"CMORI"/"CME"/"CPME") 
      "groupCompanyPolicy":           #(Yes/No)
      "renewalDate":                  #("Past"/"Current"/"Future")
      "currentMonthlyCost":           #Current insurer monthly cost 
      "currentInsurerProvider":       #Current insurer provider
      "currentProduct":               #Current insurer product (depends on Current insurer provider)
      "currentProductVariant":        #Current product variant (depends on Current insurer provider)
      "currentHospitalList":          #Current hospital list (depends on Current insurer provider)
    },
    "affordableMonthlyBudget":  # Affordable monthly budget (amount of money)
    "startDate":                #("Current"/"Future")
    "configureQuotes":{ #Configuration quote details. Follow format below if you want to configure quote. (section 7)
    },
    "editQuote":{       #Edit quote details. Follow format below if you want to edit quote. (section 8)
    },
    "applicationForm": {
      "completeApplicationOnline":      #(Yes/No) 
      "signatureDateOnApplication":     #("Past"/"Current")
    },
    "completedApplicationFormFile": [], #List name of Completed application form user wants to upload if "Completed application online" is No
    "paymentDetail": {
      "personalAccount":      #(Yes/No).   If this option is "Yes", all third party payer details below can be left blank as "".
      "payerAccountType":     #Payer's account type ("Sole"/"Joint"/"Company")
      "payerCompany":         #Payer's company name - can be left blank as "" if Account type is not "Company"
      "payerFirstName":       #Payer's first name
      "payerLastName":        #Payer's last name
      "payerMiddleNames":     #Payer's middle name
      "payerDateOfBirth":     #Payer's date of birth (dd/MM/yyyy)
      "payerGenderAtBirth":   #Payer's gender at birth (Male/Female)
      "payerTitle":           #Payer's title
      "payerPhoneNumber":     #Payer's phone number
      "payerEmailAddress":    #Payer's email address
      "payerPostcode":        #Payer's postcode
    },
    "directDebitGuaranteeDetail": {
      "declarationAgreedBy":  #Declaration agreer name
      "declarationAgreeDate": #("Past"/"Current"/"Future")
      "preferredPaymentDay":  #Preferred payment day
      "nameOnAccount":        #Name on account
      "accountNumber":        #Account number
      "sortCode":             #Sort code of account
    }
    "pmcFile": [],            #Name of PMC file user wants to upload,
    #Accept/Decline policy after onboarding successful (Only regression tests)
    "acceptOrRejectPolicy": {
      "status":               #Accept/Decline
      "declineReason":        #Reason for declining policy
    }
  }
  ```

### 5. Partner details format:
In case the client has a partner, the partner's information needs to be added to the JSON data file with the following format:
- New MORI journey:
  ```bash
  "partner": {
    "partnerDetails": {
      "genderAtBirth":    #Partner's gender at birth ("Male"/"Female")
      "title":            #Partner's title
      "occupation":       #Partner's occupation ("Other"/"Student (Full Time)"/"Doctor"/"Doctor - Retired"/"Medical Practitioner - GP"/"Medical Practitioner - surgeon"/"Dentist"/"Dentist - Retired"/"Dental Assistant"/"Dental Hygienist")
      "dateOfBirth":      #Partner's date of birth
    },
    "otherQuestions": {
      "ukResident":       #(Yes/No)
      "gpRegister":       #(Yes/No)
      "visaApplication":  #(Yes/No)
      "tobaccoProduct":   #(Yes/No)
    },
    "axaQuestions": {
      "heartCondition":   #(Yes/No)
      "stroke":           #(Yes/No)
      "cancer":           #(Yes/No)
      "diabetes":         #(Yes/No)
      "mentalIllness":    #(Yes/No)
    },
    "claimHistory": { #If client don't have current policy, all claim history details can be left blank as "".
      "yearsCovered":       #(0 years/1 year/2 years/3 years/4 years/5 years/6 years/7 years/8 years/9 years/10 years/11 years/12 years/13 years/14 years/15 years)
      "claimsLast5Years":   #(None/1 claim/2 claims/3+ claims)
      "dateOfLastClaim":    #(Within 12 months/Within 2 years/Within 3 years/Within 4 years/Within 5 years/5+ years ago)
    },
    "medicalNote": {
      "medicalCondition":    #Partner's last/current medical condition. This can be left blank as "" when partner don't have medical notes.
      "medicalNotes":        #Partner's medical note    
    },
    "exeterQuestion": {
      "smoke":               #(Yes/No)
    }
  }
  ```
- New FMU journey:
  ```bash
  "partner": {
    "partnerDetails": {
      "genderAtBirth":    #Partner's gender at birth ("Male"/"Female")
      "title":            #Partner's title
      "occupation":       #Partner's occupation ("Other"/"Client"/"Student (Full Time)"/"Doctor"/"Doctor – Retired"/"Medical Practitioner – GP"/"Medical Practitioner – surgeon"/"Dentist"/"Dentist – Retired"/"Dental Assistant"/"Dental Hygienist")
      "dateOfBirth":      #Partner's date of birth
    },
    "otherQuestions": {
      "ukResident":       #(Yes/No)
      "gpRegister":       #(Yes/No)
      "visaApplication":  #(Yes/No)
      "tobaccoProduct":   #(Yes/No)
    },
    "axaQuestions": {
      "heartCondition":   #(Yes/No)
      "stroke":           #(Yes/No)
      "cancer":           #(Yes/No)
      "diabetes":         #(Yes/No)
      "mentalIllness":    #(Yes/No)
    },
    "claimHistory": { #If client don't have current policy, all claim history details can be left blank as "".
      "yearsCovered":       #(0 years/1 year/2 years/3 years/4 years/5 years/6 years/7 years/8 years/9 years/10 years/11 years/12 years/13 years/14 years/15 years)
      "claimsLast5Years":   #(None/1 claim/2 claims/3+ claims)
      "dateOfLastClaim":    #(Within 12 months/Within 2 years/Within 3 years/Within 4 years/Within 5 years/5+ years ago)
    },
    "medicalNote": {
      "medicalCondition":    #Partner's last/current medical condition. This can be left blank as "" when partner don't have medical notes.
      "medicalNotes":        #Partner's medical note    
    },
    "exeterQuestion": {
      "smoke":                            #(Yes/No)
      "diabetes":                         #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
      "diabetesNote":                     #Full diabetes's note
      "tumourOrCancer":                   #(Yes/No)  .If this option is "Yes", "tumourOrCancerNote" below must be added, otherwise it can be left blank as "".
      "tumourOrCancerNote":               #Full tumour or cancer note
      "heartProblem":                     #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
      "heartProblemNote":                 #Full heart problem note
      "strokeOrTIA":                      #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
      "strokeOrTIANote":                  #Full stroke or TIA note
      "circulationProblems":              #(Yes/No)  .If this option is "Yes", "circulationProblemsNote" below must be added, otherwise it can be left blank as "".
      "circulationProblemsNote":          #Full circulation problems note
      "surgeryBoneOrJoint":               #(Yes/No)  .If this option is "Yes", "surgeryBoneOrJointNote" below must be added, otherwise it can be left blank as "".
      "surgeryBoneOrJointNote":           #Full surgery bone or joint note
      "hivHepatitisBOrC":                 #(Yes/No)  .If this option is "Yes", "hivHepatitisBOrCNote" below must be added, otherwise it can be left blank as "".
      "hivHepatitisBOrCNote":             #Full HIV, hepatitis B or C note
      "multipleSclerosisOrEpilepsy":      #(Yes/No)  .If this option is "Yes", "multipleSclerosisOrEpilepsyNote" below must be added, otherwise it can be left blank as "".
      "multipleSclerosisOrEpilepsyNote":  #Full multiple sclerosis or epilepsy note
      "stomachIntestineLiverGallBladderOrBowel":     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
      "stomachIntestineLiverGallBladderOrBowelNote": #Full stomach, intestine, liver, gall bladder or bowel note
      "likeMentalHealthCover1":           #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress1" below must be added, otherwise it can be removed.
      "anxietyDepressionStress1":         #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress1Note" below must be added, otherwise it can be left blank as "".
      "anxietyDepressionStress1Note":     #Full anxiety, depression, stress note
      "migraines":                        #(Yes/No)  .If this option is "Yes", "migrainesNote" below must be added, otherwise it can be left blank as "".
      "migrainesNote":                    #Full migraines note
      "nervePainMuscleBoneOrJoint":       #(Yes/No)  .If this option is "Yes", "nervePainMuscleBoneOrJointNote" below must be added, otherwise it can be left blank as "".
      "nervePainMuscleBoneOrJointNote"    #Full nerve pain, muscle bone or joint note
      "highBloodPressure":                #(Yes/No)  .If this option is "Yes", "highBloodPressureNote" below must be added, otherwise it can be left blank as "".
      "highBloodPressureNote":            #Full high blood pressure note
      "kidneyBladderOrUrinary":           #(Yes/No)  .If this option is "Yes", "kidneyBladderOrUrinaryNote" below must be added, otherwise it can be left blank as "".
      "kidneyBladderOrUrinaryNote":       #Full kidney bladder or urinary note
      "asthmaBronchitisOrRespiratoryProblems":      #(Yes/No)  .If this option is "Yes", "asthmaBronchitisOrRespiratoryProblemsNote" below must be added, otherwise it can be left blank as "".
      "asthmaBronchitisOrRespiratoryProblemsNote":  #Full asthma, bronchitis or respiratory problems note
      "skinDisease":                      #(Yes/No)  .If this option is "Yes", "skinDiseaseNote" below must be added, otherwise it can be left blank as "".
      "skinDiseaseNote":                  #Full skin disease note
      "eyesEarsNoseThroat":               #(Yes/No)  .If this option is "Yes", "eyesEarsNoseThroatNote" below must be added, otherwise it can be left blank as "".
      "eyesEarsNoseThroatNote":           #Full eyes, ears, nose, throat note
      "hormonalProblems":                 #(Yes/No)  .If this option is "Yes", "hormonalProblemsNote" below must be added, otherwise it can be left blank as "".
      "hormonalProblemsNote":             #Full hormonal problems note
      "bloodDisorders":                   #(Yes/No)  .If this option is "Yes", "bloodDisordersNote" below must be added, otherwise it can be left blank as "".
      "bloodDisordersNote":               #Full blood disorders note
      "hernia":                           #(Yes/No)  .If this option is "Yes", "herniaNote" below must be added, otherwise it can be left blank as "".
      "herniaNote":                       #Full hernia note
      "prostateConditionsOrGynaecologicalDisorder":     #(Yes/No)  .If this option is "Yes", "prostateConditionsOrGynaecologicalDisorderNote" below must be added, otherwise it can be left blank as "".
      "prostateConditionsOrGynaecologicalDisorderNote": #Full prostate conditions/gynaecological disorder note
      "likeMentalHealthCover2":           #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress2" below must be added, otherwise it can be removed.
      "anxietyDepressionStress2":         #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress2Note" below must be added, otherwise it can be left blank as "".
      "anxietyDepressionStress2Note":     #Full anxiety, depression, stress note
      "anyMedicalConditionsReceiveTreatment":     #(Yes/No)  .If this option is "Yes", "anyMedicalConditionsReceiveTreatmentNote" below must be added, otherwise it can be left blank as "".
      "anyMedicalConditionsReceiveTreatmentNote": #Full any medical conditions receive treatment note
      "beAdvisedToTakeMedicine":          #(Yes/No)  .If this option is "Yes", "beAdvisedToTakeMedicineNote" below must be added, otherwise it can be left blank as "".
      "beAdvisedToTakeMedicineNote":      #Full any advised to take medicine note
    }
  }
  ```
- Switch MORI/FMU journey:
  ```bash
  "partner": {
    "partnerDetails": {
      "genderAtBirth":    #Partner's gender at birth ("Male"/"Female")
      "title":            #Partner's title
      "occupation":       #Partner's occupation ("Other"/"Student (Full Time)"/"Doctor"/"Doctor - Retired"/"Medical Practitioner - GP"/"Medical Practitioner - surgeon"/"Dentist"/"Dentist - Retired"/"Dental Assistant"/"Dental Hygienist")
      "dateOfBirth":      #Partner's date of birth
    },
    "otherQuestions": {
      "ukResident":       #(Yes/No)
      "gpRegister":       #(Yes/No)
      "visaApplication":  #(Yes/No)
      "tobaccoProduct":   #(Yes/No)
    },
    "axaQuestions": {
      "heartCondition":   #(Yes/No)
      "stroke":           #(Yes/No)
      "cancer":           #(Yes/No)
      "diabetes":         #(Yes/No)
      "mentalIllness":    #(Yes/No)
    },
    "claimHistory": { #If client don't have current policy, all claim history details can be left blank as "".
      "yearsCovered":       #(0 years/1 year/2 years/3 years/4 years/5 years/6 years/7 years/8 years/9 years/10 years/11 years/12 years/13 years/14 years/15 years)
      "claimsLast5Years":   #(None/1 claim/2 claims/3+ claims)
      "dateOfLastClaim":    #(Within 12 months/Within 2 years/Within 3 years/Within 4 years/Within 5 years/5+ years ago)
    },
    "medicalNote": {
      "medicalCondition":    #Partner's last/current medical condition. This can be left blank as "" when partner don't have medical notes.
      "medicalNotes":        #Partner's medical note    
    },
    "exeterQuestion": {
      "smoke":                                    #(Yes/No)
      "consultationsInvestigationsTreatment":     #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsTreatmentNote" below must be added, otherwise it can be left blank as "".
      "consultationsInvestigationsTreatmentNote": #Consultations, investigations or treatment planned in next 12 months note
      "consultationsInvestigationsSymptoms":      #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsSymptomsNote" below must be added, otherwise it can be left blank as "".
      "consultationsInvestigationsSymptomsNote":  #Consultations, investigations, symptoms in last 12 months note
      "heartProblem":                 #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
      "heartProblemNote":             #Full heart problem note
      "cancer":                       #(Yes/No)  .If this option is "Yes", "cancerNote" below must be added, otherwise it can be left blank as "".
      "cancerNote":                   #Full cancer note
      "strokeOrTIA":                  #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
      "strokeOrTIANote":              #Full stroke or TIA note
      "mentalHealthCover":            #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress" below must be added, otherwise it can be removed.
      "anxietyDepressionStress":      #(Yes/No)  .If this option is "Yes", "anxietyDepressionStressNote" below must be added, otherwise it can be left blank as "".
      "anxietyDepressionStressNote":  #Full anxiety, depression, stress note
      "jointReplacement":             #(Yes/No)  .If this option is "Yes", "jointReplacementNote" below must be added, otherwise it can be left blank as "".
      "jointReplacementNote":         #Full joint replacement note
      "diabetes":                     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
      "diabetesNote":                 #Full diabetes note
      }
  }
  ```

### 6. Dependant details format:
In case the customer has 1 or more dependants, the dependant's information needs to be added to the JSON data file with the following format:
- _**Note:**_ If there is more than 1 dependency, add the same structure (`{"dependantDetails": {...}}, "otherQuestions": {...}, "axaQuestions": {...}`) to the dependant array (`"dependant":[ ]`) and add details of that dependant.

- New MORI journey:
```bash
  "dependant": [
    {
      "dependantDetails": {
        "genderAtBirth":    #Dependant's gender at birth ("Male"/"Female")
        "title":            #Dependant's title
        "child":            #Dependant is child or not (Yes/No)
        "occupation":       #Dependant's occupation - dependant is adult ("Other"/"Student (Full Time)"/"Doctor"/"Doctor - Retired"/"Medical Practitioner - GP"/"Medical Practitioner - surgeon"/"Dentist"/"Dentist - Retired"/"Dental Assistant"/"Dental Hygienist")
        "dateOfBirth":      #Dependant's date of birth
      },
      "otherQuestions": {
        "ukResident":       #(Yes/No)
        "gpRegister":       #(Yes/No)
        "visaApplication":  #(Yes/No)
        "tobaccoProduct":   #(Yes/No)
      },
      "axaQuestions": {
        "heartCondition":   #(Yes/No)
        "stroke":           #(Yes/No)
        "cancer":           #(Yes/No)
        "diabetes":         #(Yes/No)
        "mentalIllness":    #(Yes/No)
      },
      "claimHistory": { #If client don't have current policy, all claim history details can be left blank as "".
        "yearsCovered":       #(0 years/1 year/2 years/3 years/4 years/5 years/6 years/7 years/8 years/9 years/10 years/11 years/12 years/13 years/14 years/15 years)
        "claimsLast5Years":   #(None/1 claim/2 claims/3+ claims)
        "dateOfLastClaim":    #(Within 12 months/Within 2 years/Within 3 years/Within 4 years/Within 5 years/5+ years ago)
      },
      "medicalNote": {
        "medicalCondition":    #Dependant's last/current medical condition. This can be left blank as "" when dependant don't have medical notes.
        "medicalNotes":        #Dependant's medical note    
      },
      "exeterQuestion": {
        "smoke":               #(Yes/No)
      }
    }
  ]
  ```
- New FMU journey:
```bash
  "dependant": [
    {
      "dependantDetails": {
        "genderAtBirth":    #Dependant's gender at birth ("Male"/"Female")
        "title":            #Dependant's title
        "child":            #Dependant is child or not (Yes/No)
        "occupation":       #Dependant's occupation - dependant is adult ("Other"/"Student (Full Time)"/"Doctor"/"Doctor - Retired"/"Medical Practitioner - GP"/"Medical Practitioner - surgeon"/"Dentist"/"Dentist - Retired"/"Dental Assistant"/"Dental Hygienist")
        "dateOfBirth":      #Dependant's date of birth
      },
      "otherQuestions": {
        "ukResident":       #(Yes/No)
        "gpRegister":       #(Yes/No)
        "visaApplication":  #(Yes/No)
        "tobaccoProduct":   #(Yes/No)
      },
      "axaQuestions": {
        "heartCondition":   #(Yes/No)
        "stroke":           #(Yes/No)
        "cancer":           #(Yes/No)
        "diabetes":         #(Yes/No)
        "mentalIllness":    #(Yes/No)
      },
      "claimHistory": { #If client don't have current policy, all claim history details can be left blank as "".
        "yearsCovered":       #(0 years/1 year/2 years/3 years/4 years/5 years/6 years/7 years/8 years/9 years/10 years/11 years/12 years/13 years/14 years/15 years)
        "claimsLast5Years":   #(None/1 claim/2 claims/3+ claims)
        "dateOfLastClaim":    #(Within 12 months/Within 2 years/Within 3 years/Within 4 years/Within 5 years/5+ years ago)
      },
      "medicalNote": {
        "medicalCondition":    #Dependant's last/current medical condition. This can be left blank as "" when dependant don't have medical notes.
        "medicalNotes":        #Dependant's medical note    
      },
      "exeterQuestion": {
        "smoke":                            #(Yes/No)
        "diabetes":                         #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "diabetesNote":                     #Full diabetes's note
        "tumourOrCancer":                   #(Yes/No)  .If this option is "Yes", "tumourOrCancerNote" below must be added, otherwise it can be left blank as "".
        "tumourOrCancerNote":               #Full tumour or cancer note
        "heartProblem":                     #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
        "heartProblemNote":                 #Full heart problem note
        "strokeOrTIA":                      #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
        "strokeOrTIANote":                  #Full stroke or TIA note
        "circulationProblems":              #(Yes/No)  .If this option is "Yes", "circulationProblemsNote" below must be added, otherwise it can be left blank as "".
        "circulationProblemsNote":          #Full circulation problems note
        "surgeryBoneOrJoint":               #(Yes/No)  .If this option is "Yes", "surgeryBoneOrJointNote" below must be added, otherwise it can be left blank as "".
        "surgeryBoneOrJointNote":           #Full surgery bone or joint note
        "hivHepatitisBOrC":                 #(Yes/No)  .If this option is "Yes", "hivHepatitisBOrCNote" below must be added, otherwise it can be left blank as "".
        "hivHepatitisBOrCNote":             #Full HIV, hepatitis B or C note
        "multipleSclerosisOrEpilepsy":      #(Yes/No)  .If this option is "Yes", "multipleSclerosisOrEpilepsyNote" below must be added, otherwise it can be left blank as "".
        "multipleSclerosisOrEpilepsyNote":  #Full multiple sclerosis or epilepsy note
        "stomachIntestineLiverGallBladderOrBowel":     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "stomachIntestineLiverGallBladderOrBowelNote": #Full stomach, intestine, liver, gall bladder or bowel note
        "likeMentalHealthCover1":           #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress1" below must be added, otherwise it can be removed.
        "anxietyDepressionStress1":         #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress1Note" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStress1Note":     #Full anxiety, depression, stress note
        "migraines":                        #(Yes/No)  .If this option is "Yes", "migrainesNote" below must be added, otherwise it can be left blank as "".
        "migrainesNote":                    #Full migraines note
        "nervePainMuscleBoneOrJoint":       #(Yes/No)  .If this option is "Yes", "nervePainMuscleBoneOrJointNote" below must be added, otherwise it can be left blank as "".
        "nervePainMuscleBoneOrJointNote"    #Full nerve pain, muscle bone or joint note
        "highBloodPressure":                #(Yes/No)  .If this option is "Yes", "highBloodPressureNote" below must be added, otherwise it can be left blank as "".
        "highBloodPressureNote":            #Full high blood pressure note
        "kidneyBladderOrUrinary":           #(Yes/No)  .If this option is "Yes", "kidneyBladderOrUrinaryNote" below must be added, otherwise it can be left blank as "".
        "kidneyBladderOrUrinaryNote":       #Full kidney bladder or urinary note
        "asthmaBronchitisOrRespiratoryProblems":      #(Yes/No)  .If this option is "Yes", "asthmaBronchitisOrRespiratoryProblemsNote" below must be added, otherwise it can be left blank as "".
        "asthmaBronchitisOrRespiratoryProblemsNote":  #Full asthma, bronchitis or respiratory problems note
        "skinDisease":                      #(Yes/No)  .If this option is "Yes", "skinDiseaseNote" below must be added, otherwise it can be left blank as "".
        "skinDiseaseNote":                  #Full skin disease note
        "eyesEarsNoseThroat":               #(Yes/No)  .If this option is "Yes", "eyesEarsNoseThroatNote" below must be added, otherwise it can be left blank as "".
        "eyesEarsNoseThroatNote":           #Full eyes, ears, nose, throat note
        "hormonalProblems":                 #(Yes/No)  .If this option is "Yes", "hormonalProblemsNote" below must be added, otherwise it can be left blank as "".
        "hormonalProblemsNote":             #Full hormonal problems note
        "bloodDisorders":                   #(Yes/No)  .If this option is "Yes", "bloodDisordersNote" below must be added, otherwise it can be left blank as "".
        "bloodDisordersNote":               #Full blood disorders note
        "hernia":                           #(Yes/No)  .If this option is "Yes", "herniaNote" below must be added, otherwise it can be left blank as "".
        "herniaNote":                       #Full hernia note
        "prostateConditionsOrGynaecologicalDisorder":     #(Yes/No)  .If this option is "Yes", "prostateConditionsOrGynaecologicalDisorderNote" below must be added, otherwise it can be left blank as "".
        "prostateConditionsOrGynaecologicalDisorderNote": #Full prostate conditions/gynaecological disorder note
        "likeMentalHealthCover2":           #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress2" below must be added, otherwise it can be removed.
        "anxietyDepressionStress2":         #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress2Note" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStress2Note":     #Full anxiety, depression, stress note
        "anyMedicalConditionsReceiveTreatment":     #(Yes/No)  .If this option is "Yes", "anyMedicalConditionsReceiveTreatmentNote" below must be added, otherwise it can be left blank as "".
        "anyMedicalConditionsReceiveTreatmentNote": #Full any medical conditions receive treatment note
        "beAdvisedToTakeMedicine":          #(Yes/No)  .If this option is "Yes", "beAdvisedToTakeMedicineNote" below must be added, otherwise it can be left blank as "".
        "beAdvisedToTakeMedicineNote":      #Full any advised to take medicine note
      }
    }
  ]
  ```
- Switch MORI/FMU journey:
```bash
  "dependant": [
    {
      "dependantDetails": {
        "genderAtBirth":    #Dependant's gender at birth ("Male"/"Female")
        "title":            #Dependant's title
        "child":            #Dependant is child or not (Yes/No)
        "occupation":       #Dependant's occupation - dependant is adult ("Other"/"Student (Full Time)"/"Doctor"/"Doctor - Retired"/"Medical Practitioner - GP"/"Medical Practitioner - surgeon"/"Dentist"/"Dentist - Retired"/"Dental Assistant"/"Dental Hygienist")
        "dateOfBirth":      #Dependant's date of birth
      },
      "otherQuestions": {
        "ukResident":       #(Yes/No)
        "gpRegister":       #(Yes/No)
        "visaApplication":  #(Yes/No)
        "tobaccoProduct":   #(Yes/No)
      },
      "axaQuestions": {
        "heartCondition":   #(Yes/No)
        "stroke":           #(Yes/No)
        "cancer":           #(Yes/No)
        "diabetes":         #(Yes/No)
        "mentalIllness":    #(Yes/No)
      },
      "claimHistory": { #If client don't have current policy, all claim history details can be left blank as "".
        "yearsCovered":       #(0 years/1 year/2 years/3 years/4 years/5 years/6 years/7 years/8 years/9 years/10 years/11 years/12 years/13 years/14 years/15 years)
        "claimsLast5Years":   #(None/1 claim/2 claims/3+ claims)
        "dateOfLastClaim":    #(Within 12 months/Within 2 years/Within 3 years/Within 4 years/Within 5 years/5+ years ago)
      },
      "medicalNote": {
        "medicalCondition":    #Dependant's last/current medical condition. This can be left blank as "" when dependant don't have medical notes.
        "medicalNotes":        #Dependant's medical note    
      },
      "exeterQuestion": {
        "smoke":                                    #(Yes/No)
        "consultationsInvestigationsTreatment":     #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsTreatmentNote" below must be added, otherwise it can be left blank as "".
        "consultationsInvestigationsTreatmentNote": #Consultations, investigations or treatment planned in next 12 months note
        "consultationsInvestigationsSymptoms":      #(Yes/No)  .If this option is "Yes", "consultationsInvestigationsSymptomsNote" below must be added, otherwise it can be left blank as "".
        "consultationsInvestigationsSymptomsNote":  #Consultations, investigations, symptoms in last 12 months note
        "heartProblem":                 #(Yes/No)  .If this option is "Yes", "heartProblemNote" below must be added, otherwise it can be left blank as "".
        "heartProblemNote":             #Full heart problem note
        "cancer":                       #(Yes/No)  .If this option is "Yes", "cancerNote" below must be added, otherwise it can be left blank as "".
        "cancerNote":                   #Full cancer note
        "strokeOrTIA":                  #(Yes/No)  .If this option is "Yes", "strokeOrTIANote" below must be added, otherwise it can be left blank as "".
        "strokeOrTIANote":              #Full stroke or TIA note
        "mentalHealthCover":            #(Yes/No)  .If this option is "Yes", "anxietyDepressionStress" below must be added, otherwise it can be removed.
        "anxietyDepressionStress":      #(Yes/No)  .If this option is "Yes", "anxietyDepressionStressNote" below must be added, otherwise it can be left blank as "".
        "anxietyDepressionStressNote":  #Full anxiety, depression, stress note
        "jointReplacement":             #(Yes/No)  .If this option is "Yes", "jointReplacementNote" below must be added, otherwise it can be left blank as "".
        "jointReplacementNote":         #Full joint replacement note
        "diabetes":                     #(Yes/No)  .If this option is "Yes", "diabetesNote" below must be added, otherwise it can be left blank as "".
        "diabetesNote":                 #Full diabetes note
      }
    }
  ]
  ```

### 7. Configure Quotes format:
In case you want to update the quotes' configuration, new configuration details needs to be added to the JSON data file with the following format:
```bash
  "configureQuotes":{
    "underwritingType":   #("MORI"/"FMU"). This can be left blank as "" when underwriting type has not changed.
    "hospitalList":       #("Reduced"/"Standard"/"Extended"/"Guided Option")
    "outpatient":         #("Zero"/"Low"/"Medium"/"Full")
    "excess":             #("Nil"/"£100"/"£150"/"£200"/"£250"/"£500"/"£1000"/"£3000"/"£5000")
    }
  ```

### 8. The Exeter - Edit Quote format:
In case you want to edit the quote's details, new quote's details needs to be added to the JSON data file with the following format:
```bash
  "editQuote":{
    "underwritingType":   #("MORI"/"FMU"). This can be left blank as "" when underwriting type has not changed.
    "paymentFrequency":   #("Monthly"/"Annually")
    "excess":             #("None"/"£100"/"£250"/"£500"/"£1000"/"£3000"/"£5000")
    "outpatient":         #("None"/"£500"/"£1000"/"Full")
    "hospitalList":       #("Essential"/"Standard"/"Extended")
    "unlimitedOutpatient": #("No Cover"/"Unlimited")
    "therapies":          #("None"/"£500"/"£1000"/"Unlimited")
    "mentalHealth":       #(Yes/No)
    "ncdRequested":       #(Yes/No)
    "protectedNCD":       #(Yes/No)
    "excludeApplicant":   #String of all applicants want to exclude (ex: "Primary, Partner, Dependant 1, Dependant 2")
    }
  ```

