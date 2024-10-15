# **Client Journey Guideline:**

## **Note:**
- This script supports Client Journey - Smoke test & Regression test
  - **Smoke test:** only simple cases (simple case is not include add medical note, configure quotes, edit quotes, verify quotation docs, add disclosures note, add third party payer details,...)
  - **Regression test:** steps for each case base on _**Regression Pack FCNG.xlxs**_ file
  - Name and Email address of Primary, Partner, Dependants are generated randomly.


- To run all client journey scenarios, run by ClientJourneySmokeTestRunnerTest runner file (smoke test)/ RegressionClientJourneyRunnerTest runner file (regression test) or run by command below:
  ```bash
  # Run ClientJourneySmokeTestRunnerTest file (to run Smoke test - Client journey scenarios): 
      mvn clean test -Dtest="core.runners.ClientJourneySmokeTestRunnerTest"
      
  # Run RegressionClientJourneyRunnerTest file (to run Regression test - Client journey scenarios):    
      mvn clean test -Dtest="core.runners.RegressionClientJourneyRunnerTest" 
  ```
  - You also can change the tag in runner file to the tag of specific journey scenario you want to run
  

- Before running the script, make sure:
  - System Admin account and Network Admin account **must not** be locked
  - **Setup data:** Data specific for the journey has been fully added/updated. (data files are JSON files,  stored in folder "**resources/data/journey**"). 
  - **Setup feature files:** Add/update the data file name below the scenarios in the feature file. (feature files stored in folder "**resources/features/clientjourney**")
  - **Add upload files:**
    - For Switch journey, make sure the PMC file that the user wants to upload has been added to the "**uploaddata**" folder (path:"**_src/test/resources/data/uploaddata_**").
    - For No online application form journey, make sure the Completed application form file that the user wants to upload has been added to the "**uploaddata**" folder
    - For Bupa journey-third party payer Company, make sure the Third party payer form zip that the user wants to upload has been added to the "**uploaddata**" folder
  - For Regression journeys - client portal steps, input your mailtrap credential into **_mailtrap_credentials.json_** file (path: **_src/test/resources/data/mailtrap_credentials.json_**)
     ```bash
     {
        "email":      #your mailtrap email
        "password":   #your password
     }
     ```
  - For Regression Axa, Exeter or Vitality, make sure that the account of Axa/Exter/Vitality provider user is created, follow the details below:
    ```bash
    {
      "email": "axaprovideradmin@test.com",
      "password": "Secret123!",
      "firstName": "axaProvider",
      "lastName": "Admin"
    }
    ```
    ```bash
    {
      "email": "exeterprovideradmin@test.com",
      "password": "Secret123!",
      "fullName": "exeterProvider Admin",
      "userName": "exeterProvider Admin"
    }
    ```
    ```bash
    {
      "email": "vitalityprovideradmin@test.com",
      "password": "Secret123!",
      "fullName": "vitalityProvider Admin",
      "userName": "vitalityProvider Admin"
    }
    ```

------------------------------------------------------------
## **Journey - Static data format:**
Static data is the data that will be fixed during running all test cases, and only changed when the system changes. These data are stored in the "**_staticdata/journey_**" folder as JSON files, including:
  1. Underwriting Type name
  2. Quote Comparison - each provider quote details mapping dictionary
  3. Quotation Summary - each provider default quote details
  4. Underwriting Summary helper text for each provider


### 1. Underwriting Type name:
- Underwriting Type full name are specified in **_underwriting_type_name.json_** file (path: "**_src/test/resources/data/staticdata/journey/underwriting_type_name.json_**")
  ```bash
    {
      "mori": "Moratorium",
      "fmu": "Full Medical Underwriting",
      "cmori": "Continued Moratorium",
      "cme": "Continued Medical Exclusions",
      "cpme":  "Continued Personal Medical Exclusions",
      "mhd": "Medical History Disregarded"
    }
  ```

### 2. Quote Comparison - each provider quote details mapping dictionary:
- This is the mapping rule of each provider quote on Quote Comparison page, base on Quote Comparison FS v22
- This file is specified in **_quote_comparison_provider_details_mapping.json_** file (path: "**_src/test/resources/data/staticdata/journey/quote_comparison_provider_details_mapping.json_**")
- Each provider data format (Example: provider Bupa):
  ```bash
  {
    "bupa": {
    "hospitalList": {
      "reduced":            # Hospital list value when configure hospital list = Reduced
      "guided option":      # Hospital list value when configure hospital list = Guided option
      "standard":           # Hospital list value when configure hospital list = Standard
      "extended":           # Hospital list value when configure hospital list = Extended
    },
    "outpatient": {
      "zero":               # Outpatient value when configure outpatient = Zero
      "low":                # Outpatient value when configure outpatient = Low
      "medium":             # Outpatient value when configure outpatient = Medium
      "full":               # Outpatient value when configure outpatient = Full
    },
    "excessWhenOutpatientIsZero": {   # Excess value when configure outpatient = Zero and Excess = corresponding option
      "Nil": 
      "£100": 
      "£200": 
      "£250": 
      "£500": 
      "£1000": 
      "£3000": 
      "£5000": 
    },
    "excessWhenOutpatientIsLow": {    # Similarly, excess value when configure outpatient = Low and Excess = corresponding option
    },
    "excessWhenOutpatientIsMedium": { # Similarly, excess value when configure outpatient = Medium and Excess = corresponding option
    },
    "excessWhenOutpatientIsFull": {   # Similarly, excess value when configure outpatient = Full and Excess = corresponding option
    }
  },
  ```

### 3. Quotation Summary - each provider default quote details:
- This is the default value of each product quote items shown on that product panel on Quotation Summary page (when NOT edit quote), base on Quotation Summary FS v32
- This file is specified in **_default_quotation_summary_items.json_** file (path: "**_src/test/resources/data/staticdata/journey/default_quotation_summary_items.json_**")
- Each provider data format (Example: provider Aviva):
  ```bash
  {
    "aviva": {
      "healthierSolutions": {
        "cancerCover":          # Cancer cover default value 
        "dentalCover":          # Dental cover default value
        "therapiesCover":       # Therapies cover default value
        "psychiatricCover":     # Psychiatric cover default value
        "travelCover":          # Travel cover default value
        "protectedNCD":         # Protected NCD default value
        "sixWeekOptions":       # 6 week options default value
        "guidedCare":           # Guided care default value
    }
  },
  ```

### 4. Underwriting Summary helper text for each provider:
- This is the Underwriting Summary helper text of each provider displayed on Underwriting Summary page, base on Underwriting Summary FS v4.0
- This file is specified in **_underwriting_summary_helper_text.json_** file (path: "**_src/test/resources/data/staticdata/journey/underwriting_summary_helper_text.json_**")
- Data format:
  ```bash
  {
    "mori":{
      "aviva": 
      "bupa":
      "axa health":
      "the exeter":
      "vitalityhealth":
    },
    "fmu": 
  }
  ```
  