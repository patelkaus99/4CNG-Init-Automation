# **Bupa Client Journey Guideline:**

- In order to update/add/delete data files for Bupa journeys, you can navigate to the JSON data files in folder "**journey**" (path:"**_src/test/resources/data/journey/bupa_**") and update based on the described formats.
- Before running the script, make sure that the data file name for journeys have been added to the **_clientjourney_smoke_Bupa.feature_** file (path: "**_src/test/resources/features/clientjourney/smoketest/clientjourney_smoke_Bupa.feature_**")
- Name and Email address of Primary, Partner, Dependants are generated randomly
- Bupa provider user is "**Provider Admin Two**".

### 1. Bupa - New MORI format:
- **Tag:** @smoke-new-mori-bupa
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
      }
    },
    "partner": {        #Partner details and questions. Follow format below if client has partner. (section 4)     
    },
    "dependant": [      #Dependant details and questions. Follow format below if client has dependant. (section 5)     
    ],
    "currentPolicy": {  #If client has current policy, follow format for current policy as Switch journey.
    },
    "affordableMonthlyBudget":  # Affordable monthly budget (amount of money)
    "startDate":                #("Current"/"Future")
    "configureQuotes":{ #Configuration quote details. Follow format below if you want to configure quote. (section 6)
    },
    "editQuote":{       #Edit quote details. Follow format below if you want to edit quote. (section 7)
    },
    "paymentDetail": {
      "personalAccount":      #(Yes/No).   If this option is "Yes", all third party payer details below can be left blank as "".
      "payerAccountType":     #Payer's account type ("Sole"/"Company")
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
      "nameOnAccount":        #Name on account
      "accountNumber":        #Account number
      "sortCode":             #Sort code of account
    },
    "thirdPartyPayerFormZip": [],   #List name of third party payer form (zip file) want to upload. If user pay by personal account or "Sole" third party's account, this can be left blank as "". 
    #Accept/Decline policy after onboarding successful (Only regression tests)
    "acceptOrRejectPolicy": {
      "status":               #Accept/Decline
      "declineReason":        #Reason for declining policy
    }
  }
  ```

### 2. Bupa - New FMU format:
- **Tag:** @smoke-new-fmu-bupa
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
      }
    },
    "partner": {        #Partner details and questions. Follow format below if client has partner. (section 4)     
    },
    "dependant": [      #Dependant details and questions. Follow format below if client has dependant. (section 5)     
    ],
    "currentPolicy": {  #If client has current policy, follow format for current policy as Switch journey.
    },
    "affordableMonthlyBudget":  # Affordable monthly budget (amount of money)
    "startDate":                #("Current"/"Future")
    "configureQuotes":{ #Configuration quote details. Follow format below if you want to configure quote. (section 6)
    },
    "editQuote":{       #Edit quote details. Follow format below if you want to edit quote. (section 7)
    },
    "disclosureNote": {
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"heartConditions":[ ]`) and add details for note.
      "heartConditions": [
        {
          "noteMember":               #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteMedicalProblem":       #Text describe medical problem
          "noteDateOfSymptomsBegan":  #Date of symptoms began (date in the past - dd/MM/yyyy)
          "noteDateOfSymptomsEnded":  #Date of symptoms ended, this must be after date of symptoms began (date in the past - dd/MM/yyyy)
          "noteTreatment":            #Text describe treatment
          "noteCurrentStateOfCondition": #Current state of condition (Ongoing/Controlled/Recurrent/Likely to recur/Fully recovered)
          "noteNumberOfConsults":     #Number of times consulted a healthcare professional (number)
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"glandularDisorders":[ ]`) and add details for note.
      "glandularDisorders": [
        {
          "noteMember":               #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteMedicalProblem":       #Text describe medical problem
          "noteDateOfSymptomsBegan":  #Date of symptoms began (date in the past - dd/MM/yyyy)
          "noteDateOfSymptomsEnded":  #Date of symptoms ended, this must be after date of symptoms began (date in the past - dd/MM/yyyy)
          "noteTreatment":            #Text describe treatment
          "noteCurrentStateOfCondition": #Current state of condition (Ongoing/Controlled/Recurrent/Likely to recur/Fully recovered)
          "noteNumberOfConsults":     #Number of times consulted a healthcare professional (number)
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"breathingOrRespiratoryDisorders":[ ]`) and add details for note.
      "breathingOrRespiratoryDisorders": [
        {
          "noteMember":               #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteMedicalProblem":       #Text describe medical problem
          "noteDateOfSymptomsBegan":  #Date of symptoms began (date in the past - dd/MM/yyyy)
          "noteDateOfSymptomsEnded":  #Date of symptoms ended, this must be after date of symptoms began (date in the past - dd/MM/yyyy)
          "noteTreatment":            #Text describe treatment
          "noteCurrentStateOfCondition": #Current state of condition (Ongoing/Controlled/Recurrent/Likely to recur/Fully recovered)
          "noteNumberOfConsults":     #Number of times consulted a healthcare professional (number)
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"earsNoseThroatOrEye":[ ]`) and add details for note.
      "earsNoseThroatOrEye": [
        {
          "noteMember":               #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteMedicalProblem":       #Text describe medical problem
          "noteDateOfSymptomsBegan":  #Date of symptoms began (date in the past - dd/MM/yyyy)
          "noteDateOfSymptomsEnded":  #Date of symptoms ended, this must be after date of symptoms began (date in the past - dd/MM/yyyy)
          "noteTreatment":            #Text describe treatment
          "noteCurrentStateOfCondition": #Current state of condition (Ongoing/Controlled/Recurrent/Likely to recur/Fully recovered)
          "noteNumberOfConsults":     #Number of times consulted a healthcare professional (number)
        }
      ],
      #All question below, if NO note for any question, please left the answer blank as "[]". If there is 1 note, follow structure of above note.
      "stomachIntestinesLiverGallbladder": [
      ],
      "cancerTumours": [
      ],
      "skinProblems": [
      ],
      "brainOrNervousSystemDisorders": [
      ],
      "muscleOrSkeletalProblems": [
      ],
      "urinaryProblems": [
      ],
      "bloodDisorders": [
      ],
      "reproductiveSystem": [
      ],
      "dentalProblems": [
      ],
      "allergies": [
      ],
      "psychologicalDisorders": [
      ],
      "undiagnosedSymptoms": [
      ],
      "takingAnyMedicines": [
      ],
      "beCoveredHealthProblems": [
      ],
      "historyOfJointReplacementsHeartConditionsStrokes": [
      ],
      "otherHealthProblemsNotBeenPrompted": [
      ]
    },
    "paymentDetail": {
      "personalAccount":      #(Yes/No).   If this option is "Yes", all third party payer details below can be left blank as "".
      "payerAccountType":     #Payer's account type ("Sole"/"Company")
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
      "nameOnAccount":        #Name on account
      "accountNumber":        #Account number
      "sortCode":             #Sort code of account
    },
    "thirdPartyPayerFormZip": [], #List name of third party payer form (zip file) want to upload. If user pay by personal account or "Sole" third party's account, this can be left blank as "". 
    #Accept/Decline policy after onboarding successful (Only regression tests)
    "acceptOrRejectPolicy": {
      "status":               #Accept/Decline
      "declineReason":        #Reason for declining policy
    }
  }
  ```

### 3. Bupa - Switch MORI/FMU format:
- **Tag:** @smoke-switch-mori-bupa / @smoke-switch-fmu-bupa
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
      }
    },
    "partner": {        #Partner details and questions. Follow format below if client has partner. (section 4)     
    },
    "dependant": [      #Dependant details and questions. Follow format below if client has dependant. (section 5)    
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
    "configureQuotes":{ #Configuration quote details. Follow format below if you want to configure quote. (section 6)
    },
    "editQuote":{       #Edit quote details. Follow format below if you want to edit quote. (section 7)
    },
    "applicationForm": {
      "completeApplicationOnline":      #(Yes/No) 
      "signatureDateOnApplication":     #("Past"/"Current")
    },
    "completedApplicationFormFile": [], #List name of Completed application form user wants to upload if "Completed application online" is No
    "disclosureNote": {
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"beingCoveredCancer":[ ]`) and add details for note.
      "beingCoveredCancer": [
        {
          "noteMember":               #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteMedicalProblem":       #Text describe medical problem
          "noteDateOfSymptomsBegan":  #Date of symptoms began (date in the past - dd/MM/yyyy)
          "noteDateOfSymptomsEnded":  #Date of symptoms ended, this must be after date of symptoms began (date in the past - dd/MM/yyyy)
          "noteTreatment":            #Text describe treatment
          "noteCurrentStateOfCondition": #Current state of condition (Ongoing/Controlled/Recurrent/Likely to recur/Fully recovered)
          "noteNumberOfConsults":     #Number of times consulted a healthcare professional (number)
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadHeartOrCirculatory":[ ]`) and add details for note.
      "hadHeartOrCirculatory": [
        {
          "noteMember":               #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteMedicalProblem":       #Text describe medical problem
          "noteDateOfSymptomsBegan":  #Date of symptoms began (date in the past - dd/MM/yyyy)
          "noteDateOfSymptomsEnded":  #Date of symptoms ended, this must be after date of symptoms began (date in the past - dd/MM/yyyy)
          "noteTreatment":            #Text describe treatment
          "noteCurrentStateOfCondition": #Current state of condition (Ongoing/Controlled/Recurrent/Likely to recur/Fully recovered)
          "noteNumberOfConsults":     #Number of times consulted a healthcare professional (number)
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadArthriticConditionsOrJointReplacements":[ ]`) and add details for note.
      "hadArthriticConditionsOrJointReplacements": [
        {
          "noteMember":               #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteMedicalProblem":       #Text describe medical problem
          "noteDateOfSymptomsBegan":  #Date of symptoms began (date in the past - dd/MM/yyyy)
          "noteDateOfSymptomsEnded":  #Date of symptoms ended, this must be after date of symptoms began (date in the past - dd/MM/yyyy)
          "noteTreatment":            #Text describe treatment
          "noteCurrentStateOfCondition": #Current state of condition (Ongoing/Controlled/Recurrent/Likely to recur/Fully recovered)
          "noteNumberOfConsults":     #Number of times consulted a healthcare professional (number)
        }
      ]
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"haveAnyInvestigationsTreatment":[ ]`) and add details for note.
      "haveAnyInvestigationsTreatment": [
        {
          "noteMember":               #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteMedicalProblem":       #Text describe medical problem
          "noteDateOfSymptomsBegan":  #Date of symptoms began (date in the past - dd/MM/yyyy)
          "noteDateOfSymptomsEnded":  #Date of symptoms ended, this must be after date of symptoms began (date in the past - dd/MM/yyyy)
          "noteTreatment":            #Text describe treatment
          "noteCurrentStateOfCondition": #Current state of condition (Ongoing/Controlled/Recurrent/Likely to recur/Fully recovered)
          "noteNumberOfConsults":     #Number of times consulted a healthcare professional (number)
        }
      ]
    },
    "paymentDetail": {
      "personalAccount":      #(Yes/No).   If this option is "Yes", all third party payer details below can be left blank as "".
      "payerAccountType":     #Payer's account type ("Sole"/"Company")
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
      "nameOnAccount":        #Name on account
      "accountNumber":        #Account number
      "sortCode":             #Sort code of account
    }
    "pmcFile": [],            #List name of PMC file user wants to upload
    "thirdPartyPayerFormZip": [],     #List name of third party payer form (zip file) want to upload. If user pay by personal account or "Sole" third party's account, this can be left blank as "". 
    #Accept/Decline policy after onboarding successful (Only regression tests)
    "acceptOrRejectPolicy": {
      "status":               #Accept/Decline
      "declineReason":        #Reason for declining policy
    }
  }
  ```

### 4. Partner details format:
In case the client has a partner, the partner's information needs to be added to the JSON data file with the following format:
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
    }
  }
  ```

### 5. Dependant details format:
In case the customer has 1 or more dependants, the dependant's information needs to be added to the JSON data file with the following format:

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
      }
    }
  ]
  ```
_**Note:**_ If there is more than 1 dependency, add the same structure (`{"dependantDetails": {...}}, "otherQuestions": {...}, "axaQuestions": {...}`) to the dependant array (`"dependant":[ ]`) and add details of that dependant.

### 6. Configure Quotes format:
In case you want to update the quotes' configuration, new configuration details needs to be added to the JSON data file with the following format:
```bash
  "configureQuotes":{
    "underwritingStyle":  #("New"/"Switch"). This can be left blank as "" when underwriting style has not changed.
    "underwritingType":   #("MORI"/"FMU"). This can be left blank as "" when underwriting type has not changed.
    "hospitalList":       #("Reduced"/"Standard"/"Extended"/"Guided Option")
    "outpatient":         #("Zero"/"Low"/"Medium"/"Full")
    "excess":             #("Nil"/"£100"/"£150"/"£200"/"£250"/"£500"/"£1000"/"£3000"/"£5000")
    }
  ```

### 7. Bupa - Edit Quote format:
In case you want to edit the quote's details, new quote's details needs to be added to the JSON data file with the following format:
```bash
  "editQuote":{
    "underwritingStyle":  #("New"/"Switch"). This can be left blank as "" when underwriting style has not changed.
    "underwritingType":   #("MORI"/"FMU"). This can be left blank as "" when underwriting type has not changed.
    "paymentFrequency":   #("Monthly"/"Annually")
    "excess":             #("zero"/"£100"/"£150"/"£200"/"£250"/"£500"/"£1000"/"£2000")
    "outpatient":         #New: ("Limited"/"£500"/"£750"/"£1000"/"Full"); Switch: ("£500"/"£750"/"£1000"/"Full")
    "hospitalList":       #Guided Care = No: ("Essential"/"Extended"/"Extended & Central London")
                          #Guided Care = Yes:("Essential with Guided Care"/"Extended with Guided Care"/"Extended & Central London with Guided Care")
    "dental":             #("No"/"Dental 20")
    "cancer":             #("No"/"Full")
    "guidedCare":         #(Yes/No) 
    "excludeApplicant":   #String of all applicants want to exclude (ex: "Primary, Partner, Dependant 1, Dependant 2")
    }
  ```
