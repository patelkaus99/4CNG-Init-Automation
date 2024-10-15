# **Static Data Guideline:**
Static data is the data that will be fixed during running all test cases, and only changed when the system changes. These data are stored in the "staticdata" folder as JSON files, including:
1. Credentials
2. Api credentials
3. Agency codes
4. Providers & Products
5. Journey
   1. Underwriting Type name
   2. Quote Comparison - each provider quote details mapping dictionary
   3. Quotation Summary - each provider default quote details
   4. Underwriting Summary helper text for each provider
------------------------------------------------------------
## **Data format:**
### 1. Credentials:
- Valid Credentials specified in **_credentials.json_** file (path: "**_src/test/resources/data/staticdata/logincredentials/credentials.json_**")
- Valid Credentials data format:
  ```bash
  {
    "email":              #Account email
    "password":           #Account password
    "fullName":           #Account full name (including first name, middle name and last name)
    "userName":           #Account username (including first name and last name)
  },
  ```

### 2. Api Credentials:
- Valid Api credentials specified in **_api_credenditals.json_** file (path: "**_src/test/resources/data/staticdata/logincredentials/api_credenditals.json_**")
- Valid Api credentials data format:
  ```bash
  {
    "parentSlug":         #Account parentSlug
    "email":              #Account email
    "password":           #Account password
  },
  ```

### 3. Agency code:
- Valid Agency code specified in **_valid_agency_code.json_** file (path: **_"src/test/resources/data/staticdata/agencycode/valid_agency_code.json"_**)
- Valid Agency code data format:
  ```bash
  {
    "fullProviderAndProductName":    #Fullname of Provider & Product (format: Provider full name - Product full name)
    "providerNameAPI":               #API code of provider
    "productNameAPI":                #API code of product
    "agencyCode":                    #Valid Agency code
  }
  ```
  
### 4. Providers & Products:
- Provider & Product details specified in **_providers_and_products_details.json_** file (path: **_"src/test/resources/data/staticdata/providerproduct/providers_and_products_details.json"_**)
- Provider & Product details format:
  ```bash
  {
    "fullProviderAndProductName":   #Fullname of Provider & Product (format: Provider full name - Product full name)
    "providerName":                 #Fullname of Provider
    "productFullName":              #Fullname of Product
    "productShortName":             #Short name of Product
    "providerAPI":                  #API code of provider 
    "productAPI":                   #API code of product
  }
  ```
### 4. Journey:
- Journey Static data guideline is specified in **_ClientJourneyGuide_** folder
  

