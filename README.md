# **Pre-requisite:**
In order to utilise this project you need to have the following installed locally:
### Java JDK
- Download [Java JDK](https://www.oracle.com/java/technologies/downloads/#java11) version 11.
- Install and set environment variables for [Windows](https://docs.oracle.com/javase/10/install/installation-jdk-and-jre-microsoft-windows-platforms.htm#JSJIG-GUID-DAF345BA-B3E7-4CF2-B87A-B6662D691840:~:text=x64_bin.exe.-,JDK%20Installation%20Instructions%20for%20Windows,-You%20run%20a)/ [MacOs](https://docs.oracle.com/javase/10/install/installation-jdk-and-jre-macos.htm#JSJIG-GUID-F575EB4A-70D3-4AB4-A20E-DBE95171AB5F:~:text=exec%20javac%20%2Dversion-,Installing%20the%20JDK%20on%20macOS,-When%20you%20install)
  
### Maven
- Download [Maven](https://maven.apache.org/download.cgi) and set environment variables for [Windows](https://www.toolsqa.com/maven/how-to-install-maven-on-windows/)/ [MacOs](https://www.toolsqa.com/maven/how-to-install-maven-on-mac/)

### Allure
- Install Allure Report env via PowerShell and `scoop` 
    + Open PowerShell and install [Scoop](https://github.com/ScoopInstaller/Install)
  + Use below command to install Allure:
     ```bash
     scoop install allure
     ```
- Or install Allure Report env via `npm`.
    + Download and install [Nodejs](https://nodejs.org/en/download/)
    + Use below command to install Allure:
       ```bash
       npm install -g allure-commandline --save-dev
       ```
------------------------------------------------------------
# **Framework features:**
1. Uses Page factory
2. Support Runner - TestNG
3. Uses Dependency Injection Framework
4. Supports parallel execution
5. Captures screenshot on Scenario Failure
6. Supports command line execution using Maven
7. Support CI/CD integration
8. Support Allure report
------------------------------------------------------------

# **Directory structure:**

![img.png](img.png)

------------------------------------------------------------
# **Supported Browsers:**
- Chrome - default browser
- Firefox
- MS Edge
------------------------------------------------------------
# **Supported Environments:**
- Testing (default env)
  + Testing URL specified in **_test_config.properties_** (path: **_"src/test/resources/config/test_config.properties"_**)
- Staging
  + Staging URL specified in **_stg_config.properties_** (path: **_"src/test/resources/config/stg_config.properties"_**)
- Integration
  + Integration URL specified in **_int_config.properties_** (path: **_"src/test/resources/config/int_config.properties"_**)
- **Change default env:**
  + Go to ConfigLoader.java (path: **_"src/test/java/core/utils/ConfigLoader.java"_**) 
  ```bash
      #Edit this line:
      String env = System.getProperty(PARAMETER_ENV, String.valueOf(EnvType.TEST));
      #Staging env: Edit EnvType.TEST -> EnvType.STG
      #Integration env: Edit EnvType.TEST -> EnvType.INT
  ```
------------------------------------------------------------
# **Steps to use:**
### 1. Installation:
- Download or Clone project from GitHub.
- After open project, click the 'Reload All Maven Projects' icon ![img_1.png](img_1.png) on the toolbar, in the Maven tool window to reload all Maven projects.
- Input your mailtrap credential into **_mailtrap_credentials.json_** file (path: **_src/test/resources/data/mailtrap_credentials.json_**)
     ```bash
     {
        "email":      #your mailtrap email
        "password":   #your password
     }
     ```
- Generate Allure Report output folder by below command:
     ```bash
     allure generate --output allure-results
     ```
### 2. Execution:
- To build dependencies and not run test use below command:
```bash
mvn clean install -DskipTests
```
- To run all test scenarios (All Smoke test & Regression test) with default env (Testing) and browser (Chrome) use below command:
```bash
mvn clean test
```

- To run test scenario with specific env and browser, follow below examples:
```bash
#Example: env = Staging & browser = MS Edge
mvn clean test -Denv=STG -Dbrowser=edge

#Denv for each environment:
    + "Tesing env": -Denv=TEST
    + "Staging env": -Denv=STG
    + "Integration env": -Denv=INT
#Dbrowser for each browser:
    + "Chrome": -Dbrowser=chrome
    + "Firefox": -Dbrowser=firefox
    + "MS Edge": -Dbrowser=edge
```
- To run specific test runner, follow below examples:
```bash
# Run PageSmokeTestRunnerTest file (to run all Smoke test - pages navigation scenarios):
    mvn clean test -Dtest="core.runners.PagesSmokeTestRunnerTest"
    
# Run QuickQuoteSmokeTestRunnerTest file (to run Smoke test - Quick quote scenarios):  
    mvn clean test -Dtest="core.runners.QuickQuoteSmokeTestRunnerTest"
    
# Run ClientJourneySmokeTestRunnerTest file (to run Smoke test - Client journey scenarios): 
    mvn clean test -Dtest="core.runners.ClientJourneySmokeTestRunnerTest"
    
# Run RegressionClientJourneyRunnerTest file (to run Regression test - Client journey scenarios):    
    mvn clean test -Dtest="core.runners.RegressionClientJourneyRunnerTest" 
```
- To run specific scenario by tag, follow below examples:
```bash
mvn clean test -D"cucumber.filter.tags=@smoke" 
mvn clean test -D"cucumber.filter.tags=@smoke and @dashboard" 
mvn clean test -D"cucumber.filter.tags=@login or @registration" 
```
- To run specific feature by feature's path, follow below example:
```bash
mvn clean test -D"cucumber.options=src/tescct/resources/features/login/login.feature"
```
### 3. Generate Allure Report result:
- Reports for tests are written into their respective `/allure-results` directories after a successful run. To generate html report and automatically open it in a web browser, use below command:

```bash
allure serve allure-results
```
- To clean old report data, use below command:
```bash
allure generate --clean --output allure-results
```
### 4. Rerun failed cases:
- To rerun failed cases use below command:
```bash
mvn test -Dtest="core.runners.ReRunnerTestFailed" 
```
------------------------------------------------------------
# **Data:**
In order to change/add/delete valid data for this project, you can navigate to the JSON data files with corresponding paths below and update based on the described formats.
### 1. Static Data:
Static Data guideline is specified in **_StaticDataGuide.md_** file - docs folder (path: "**_docs/StaticDataGuide.md_**"), included:
- Login credentials
- Api credentials
- Agency codes
- Providers & Products name

### 2. Pages - Quick quote smoke test Guideline:
Details guideline for Pages and Quick quotes smoke test are specified in **_PagesSmokeTestGuided.md_** file - docs folder (path: "**_docs/PagesSmokeTestGuided.md_**")

### 3. Client Journey Guideline:
Guideline to setup data for each provider's client journey are specified in **_ClientJourneyGuide_** folder (path: "**_docs/ClientJourneyGuide/_**")

------------------------------------------------------------
# **Note:**
Because this project is for automated UI testing, the tests tend to be 'flaky' because of many different factors. Here is some problems that may cause automated test scenarios to Fail:
- Browser crash/bug
- Selenium serve crash/bug
- Network latency
- Page not fully loaded/missing elements on page
- Slow application response

To temporarily fix this, you can rerun the fail cases again a few more time after finished running all tests by using **_'Rerun failed cases'_** command I mention at section **4** - **Step to use**.

------------------------------------------------------------
