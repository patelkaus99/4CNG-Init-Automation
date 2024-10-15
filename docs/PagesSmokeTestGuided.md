# **Pages & Quick quotes Smoke test Guideline:**

## **Note:**
- This script support Pages smoke test and Quick quote smoke test base on SmokeTest excel file
- To run all Pages smoke test scenarios, run by PageSmokeTestRunnerTest runner file or run by command below:
    ```bash
    # Run PageSmokeTestRunnerTest file (to run all Smoke test - pages navigation scenarios):
        mvn clean test -Dtest="core.runners.PagesSmokeTestRunnerTest"
    ```
- To run all Quick quotes smoke test scenarios, run by QuickQuoteSmokeTestRunnerTest runner file or run by command below:
    ```bash
      # Run QuickQuoteSmokeTestRunnerTest file (to run Smoke test - Quick quote scenarios):
        mvn clean test -Dtest="core.runners.QuickQuoteSmokeTestRunnerTest"
    ```
- All Pages smoke test scenarios are run in 3 threads parallel. Quick quotes scenarios are not run in parallel.
- Failure cases are automatically stored (in **_target/failed-rerun.txt_**), so you can run ReRunnerTestFailed runner file to rerun only failed cases.

## **Data format:**
### 1. Registration:
- Organisation info to Registration specified in **_org_info_for_registration.json_** file (path: **_"src/test/resources/data/registration/org_info_for_registration.json"_**)
- Organisation info to Registration data format:
  ```bash
  {
    "regisCompanyName":       #Organisation's Company Name
    "regisCompanyNumber":     #Organisation's Company Number
    "regisFcaReference":      #Organisation's Fca Reference 
    "regisWebsite":           #Organisation's Website 
    "regisTitle":             #Organisation Representative's title
    "regisFirstName":         #Organisation Representative's first name
    "regisLastName":          #Organisation Representative's last name
    "regisEmailAddress":      #Organisation's email
    "regisPhoneNumbers":      #Organisation's phone numbers 
    "regisPostcode":          #Organisation's postcode 
    "regisLine1":             #Organisation's line 1 address 
    "regisLine2":             #Organisation's line 2 address 
    "regisCity":              #Organisation's city address  
    "regisCounty":            #Organisation's county address  
  }
  ```

### 2. Leads information:
- Leads information to create new lead specified in **_lead_detail_template.json_** file (path: "**_src/test/resources/data/leadtestdata/lead_detail_template.json_**")
- Lead information data format:
  ```bash
  {
    "leadType":               #Lead's type (PMI)
    "leadSource":             #Lead's source (Internal/External/Staff Referral/Refer-a-friend/Existing Client)
    "leadGenderAtBirth":      #Lead's gender at birth (Male/Female)
    "leadTitle":              #Lead's title
    "leadFirstName":          #Lead's first name
    "leadLastName":           #Lead's last name
    "leadEmailAddress":       #Lead's email
    "leadPhoneNumber":        #Lead's phone numbers
    "leadDateOfBirth":        #Lead's date of birth
    "leadPostcode":           #Lead's postcode
  },
  ```
  

