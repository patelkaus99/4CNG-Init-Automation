# **AXA Health Client Journey Guideline:**

- In order to update/add/delete data files for AXA Health journeys, you can navigate to the JSON data files in folder "**journey**" (path:"**_src/test/resources/data/journey/axa_**") and update based on the described formats.
- Before running the script, make sure that the data file name for journeys have been added to the **_clientjourney_smoke_Axa.feature_** file (path: "**_src/test/resources/features/clientjourney/smoketest/clientjourney_smoke_Axa.feature_**")
- Before running the script for Switch Axa or regression test Axa journey, make sure that the account of Axa provider user is created, follow the details below:
  ```bash
    "email": "axaprovideradmin@test.com",
    "password": "Secret123!",
    "firstName": "axaProvider",
    "lastName": "Admin"
  ```
- Name and Email address of Primary, Partner, Dependants are generated randomly

### 1. AXA Health - New MORI format:
- **Tag:** @smoke-new-mori-axa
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

### 2. AXA Health - New FMU format:
- **Tag:** @smoke-new-fmu-axa
- **Product:** inSpire & Personal Health:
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
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadConsultedWithSpecialist":[ ]`) and add details for note.
      "hadConsultedWithSpecialist": [
        {        
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessTreatmentReceived": #Text describe illness treatment received 
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "noteDateOfIllnessEnded":       #Date if illness ended, this must be after date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadSeenMedicalPractitioner":[ ]`) and add details for note.
      "hadSeenMedicalPractitioner": [
        {        
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessTreatmentReceived": #Text describe illness treatment received 
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "noteDateOfIllnessEnded":       #Date if illness ended, this must be after date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadAnyMedicalConditionOrHealthProblem":[ ]`) and add details for note.
      "hadAnyMedicalConditionOrHealthProblem": [
        {        
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessTreatmentReceived": #Text describe illness treatment received 
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "noteDateOfIllnessEnded":       #Date if illness ended, this must be after date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ]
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

- **Product:** health-on-line - Health for You:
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
    "partner": {        #Partner details and questions. Follow format below if client has partner. (section 6)     
    },
    "dependant": [      #Dependant details and questions. Follow format below if client has dependant. (section 7)     
    ],
    "currentPolicy": {  #If client has current policy, follow format for current policy as Switch journey.
    },
    "affordableMonthlyBudget":  # Affordable monthly budget (amount of money)
    "startDate":                #("Current"/"Future")
    "configureQuotes":{ #Configuration quote details. Follow format below if you want to configure quote. (section 8)
    },
    "editQuote":{       #Edit quote details. Follow format below if you want to edit quote. (section 9)
    },
    "disclosureNote": {
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadConsultedWithSpecialist":[ ]`) and add details for note.
      "hadConsultedWithSpecialist": [
        {
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessDisability":        #Text describe illness/disability
          "noteTreatmentReceived":        #Text describe treatment received
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "noteDateOfIllnessEnded":       #Date if illness ended, this must be after date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadSeenMedicalPractitioner":[ ]`) and add details for note.
      "hadSeenMedicalPractitioner": [
        {
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessDisability":        #Text describe illness/disability
          "noteTreatmentReceived":        #Text describe treatment received
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "noteDateOfIllnessEnded":       #Date if illness ended, this must be after date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadAnyMedicalConditionOrHealthProblem":[ ]`) and add details for note.
      "hadAnyMedicalConditionOrHealthProblem": [
        {
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessDisability":        #Text describe illness/disability
          "noteTreatmentReceived":        #Text describe treatment received
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "noteDateOfIllnessEnded":       #Date if illness ended, this must be after date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ]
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

### 3. AXA Health - Switch MORI/FMU format:
- **Tag:** @smoke-switch-mori-axa / @smoke-switch-fmu-axa
- **Product:** inSpire & Personal Health:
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
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"hadTreatmentInHospitalOrConsultedSpecialist":[ ]`) and add details for note.
      "hadTreatmentInHospitalOrConsultedSpecialist": [
        {
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessTreatmentReceived": #Text describe illness treatment received 
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"haveAnyTreatmentConsultationPlanned":[ ]`) and add details for note.
      "haveAnyTreatmentConsultationPlanned": [
        {
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessTreatmentReceived": #Text describe illness treatment received
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ]
    },
    #Accept/Accept with exclusions/Request information/Decline policy after onboarding successful (Only regression tests)
    "awaitingTerms": {
      "underwritingStatus":             #("Accept"/"Accept with exclusions"/"Request information"/"Decline")
      "exclusion":                      #Exclusion detail   (required only when "underwritingStatus" is "Accept with exclusions")
      "moreInfoRequired":               #Required information details   (required only when "underwritingStatus" is "Request information")
      "declineReason" :                 #Reason for declining policy    (required only when "underwritingStatus" is "Decline")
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
      "nameOnAccount":        #Name on account
      "accountNumber":        #Account number
      "sortCode":             #Sort code of account
    }
    "pmcFile": [],            #List name of PMC file user wants to upload
    #Accept/Decline policy after onboarding successful (Only regression tests)
    "acceptOrRejectPolicy": {
      "status":               #Accept/Decline
      "declineReason":        #Reason for declining policy
    }
  }
  ```

- **Product:** health-on-line - Health for You:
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
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"symptomsConsultationsTestsTreatments":[ ]`) and add details for note.
      "hadTreatmentInHospitalOrConsultedSpecialist": [
        {
          "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
          "noteIllnessDisability":        #Text describe illness/disability
          "noteTreatmentReceived":        #Text describe treatment received        
          "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
          "noteDateOfIllnessEnded":       #Date if illness ended, this must be after date of illness began (date in the past - dd/MM/yyyy)
          "notePresentStateOfHealth":     #Text describe present state of health
        }
      ],
      #If NO note for this, please left the answer blank as "[]". If there is 1 note, add below structure. If there are more than 1 notes, add the same structure (`{"noteMember": {...}}, "noteCondition": {...}, ...`) to the question array (`"symptomsConsultationsTestsTreatments":[ ]`) and add details for note.
      "haveAnyTreatmentConsultationPlanned": [
        {
         "noteMember":                   #Member have disclosure note (Primary/Partner/Dependant 1/Dependant 2/...)
         "noteIllnessDisability":        #Text describe illness/disability
         "noteDateOfIllnessBegan":       #Date of illness began (date in the past - dd/MM/yyyy)
         "noteDateOfIllnessEnded":       #Date if illness ended, this must be after date of illness began (date in the past - dd/MM/yyyy)
         "notePlannedConsultations":     #Text describe planned/pending consultations, tests or treatment
        }
      ]
    },
    #Accept/Accept with exclusions/Request information/Decline policy after onboarding successful (Only regression tests)
    "awaitingTerms": {
      "underwritingStatus":             #("Accept"/"Accept with exclusions"/"Request information"/"Decline")
      "exclusion":                      #Exclusion detail   (required only when "underwritingStatus" is "Accept with exclusions")
      "moreInfoRequired":               #Required information details   (required only when "underwritingStatus" is "Request information")
      "declineReason" :                 #Reason for declining policy    (required only when "underwritingStatus" is "Decline")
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
      "nameOnAccount":        #Name on account
      "accountNumber":        #Account number
      "sortCode":             #Sort code of account
    }
    "pmcFile": [],            #List name of PMC file user wants to upload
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

### 7. AXA Health - Edit Quote format:
In case you want to edit the quote's details, new quote's details needs to be added to the JSON data file with the following format:
- **Product:** inSpire
```bash
  "editQuote":{
    "underwritingStyle":  #("New"/"Switch"). This can be left blank as "" when underwriting style has not changed.
    "underwritingType":   #("MORI"/"FMU"). This can be left blank as "" when underwriting type has not changed.
    "paymentFrequency":   #("Monthly"/"Annually")   
    "excess":             #Configuration of Outpatient = "Low"/"Medium": ("nil"/"£100"/"£250"/"£500")
                          #Configuration of Outpatient = "Zero"/"Full": ("nil"/"£100"/"£250"/"£500"/"£1000"/"£2500"/"£5000")
    "outpatient":         #("None"/"Standard"/"Full")
    "protectedNCD":       #(Yes/No)
    "therapies":          #(Yes/No)
    "travelCover":        #("European"/"European plus adventure sports"/"Worldwide"/"Worldwide plus adventure sports"/"No")
    "mentalHealth":       #(Yes/No)
    "dental":             #(Yes/No)
    "excludeApplicant":   #String of all applicants want to exclude (ex: "Primary, Partner, Dependant 1, Dependant 2")
    }
  ```
- **Product:** Personal Health
```bash
  "editQuote":{
    "underwritingStyle":  #("New"/"Switch"). This can be left blank as "" when underwriting style has not changed.
    "underwritingType":   #("MORI"/"FMU"). This can be left blank as "" when underwriting type has not changed.
    "paymentFrequency":   #("Monthly"/"Annually")   
    "excess":             #Configuration of Outpatient = "Low"/"Medium": ("nil"/"£100"/"£250"/"£500")
                          #Configuration of Outpatient = "Zero"/"Full": ("nil"/"£100"/"£250"/"£500"/"£1000"/"£2500"/"£5000")
    "outpatient":         #("None"/"Standard"/"Full")
    "protectedNCD":       #(Yes/No)
    "therapies":          #(Yes/No)
    "travelCover":        #("European"/"European plus adventure sports"/"Worldwide"/"Worldwide plus adventure sports"/"No")
    "mentalHealth":       #(Yes/No)
    "dental":             #(Yes/No)
    "extendedCover":      #(Yes/No)
    "guidedOption":       #(Yes/No)
    "excludeApplicant":   #String of all applicants want to exclude (ex: "Primary, Partner, Dependant 1, Dependant 2")
    }
  ```
- **Product:** health-on-line - Health for You
```bash
  "editQuote":{
    "underwritingStyle":  #("New"/"Switch"). This can be left blank as "" when underwriting style has not changed.
    "underwritingType":   #("MORI"/"FMU"). This can be left blank as "" when underwriting type has not changed.
    "paymentFrequency":   #("Monthly"/"Annually")   
    "excess":             #Configuration of Outpatient = "Low"/"Medium": ("nil"/"£100"/"£250"/"£500")
                          #Configuration of Outpatient = "Zero"/"Full": ("nil"/"£100"/"£250"/"£500"/"£1000"/"£2500"/"£5000")
    "outpatient":         #("None"/"Standard"/"Full")
    "protectedNCD":       #(Yes/No)
    "therapies":          #(Yes/No)
    "travelCover":        #("European"/"European plus adventure sports"/"Worldwide"/"Worldwide plus adventure sports"/"No")
    "mentalHealth":       #(Yes/No)
    "dental":             #(Yes/No)
    "privateGPCover":     #(Yes/No)
    "excludeApplicant":   #String of all applicants want to exclude (ex: "Primary, Partner, Dependant 1, Dependant 2")
    }
  ```
