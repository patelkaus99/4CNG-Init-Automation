package core.domainobjects.journey.statisticobjects;

import core.context.TestContext;

import java.util.HashMap;

public class ProviderMappingDictionary {
    private HashMap<String,HashMap<String,String>> aviva;
    private HashMap<String,HashMap<String,String>> axa;
    private HashMap<String,HashMap<String,String>> bupa;
    private HashMap<String,HashMap<String,String>> exeter;
    private HashMap<String,HashMap<String,String>> vitality;

    public HashMap<String, HashMap<String, String>> getAviva() {
        return aviva;
    }

    public HashMap<String, HashMap<String, String>> getAxa() {
        return axa;
    }

    public HashMap<String, HashMap<String, String>> getBupa() {
        return bupa;
    }

    public HashMap<String, HashMap<String, String>> getExeter() {
        return exeter;
    }

    public HashMap<String, HashMap<String, String>> getVitality() {
        return vitality;
    }

    public HashMap<String, String> getHospitalListMapping(TestContext context,String provider){
        switch(provider.toLowerCase()){
            case "aviva":
                if (context.getClientJourney().getCountry().equals("Northern Ireland") || context.getClientJourney().getCountry().equals("Scotland")){
                    return aviva.get("hospitalListScotlandNorthernIreland");
                } else {
                    return aviva.get("hospitalList");
                }
            case "axa health":
                return axa.get("hospitalList");
            case "bupa":
                return bupa.get("hospitalList");
            case "the exeter":
                return exeter.get("hospitalList");
            case "vitalityhealth":
                return vitality.get("hospitalList");
            default:
                throw new RuntimeException("There is no quote from provider "+ provider);
        }
    }

    public HashMap<String, String> getOutpatientMapping(String provider){
        switch(provider.toLowerCase()){
            case "aviva":
                return aviva.get("outpatient");
            case "axa health":
                return axa.get("outpatient");
            case "bupa":
                return bupa.get("outpatient");
            case "the exeter":
                return exeter.get("outpatient");
            case "vitalityhealth":
                return vitality.get("outpatient");
            default:
                throw new RuntimeException("There is no quote from provider "+ provider);
        }
    }

    public String getStandardHospitalList(String provider) {
        switch(provider.toLowerCase()){
            case "aviva":
                return aviva.get("hospitalList").get("standard");
            case "axa health":
                return axa.get("hospitalList").get("standard");
            case "bupa":
                return bupa.get("hospitalList").get("standard");
            case "the exeter":
                return exeter.get("hospitalList").get("standard");
            case "vitalityhealth":
                return vitality.get("hospitalList").get("standard");
            default:
                throw new RuntimeException("There is no quote from provider "+ provider);
        }
    }

    public String getMediumOutpatient(String provider){
        switch(provider.toLowerCase()){
            case "aviva":
                return aviva.get("outpatient").get("medium");
            case "axa health":
                return axa.get("outpatient").get("medium");
            case "bupa":
                return bupa.get("outpatient").get("medium");
            case "the exeter":
                return exeter.get("outpatient").get("medium");
            case "vitalityhealth":
                return vitality.get("outpatient").get("medium");
            default:
                throw new RuntimeException("There is no quote from provider "+ provider);
        }
    }

    public HashMap<String, String> getExcessMapping(String provider, String outpatientOption){
        switch(provider.toLowerCase()){
            case "aviva":
                switch (outpatientOption) {
                    case "Zero":
                        return aviva.get("excessWhenOutpatientIsZero");
                    case "Low":
                        return aviva.get("excessWhenOutpatientIsLow");
                    case "Medium":
                        return aviva.get("excessWhenOutpatientIsMedium");
                    case "Full":
                        return aviva.get("excessWhenOutpatientIsFull");
                }
            case "axa health":
                switch (outpatientOption) {
                    case "Zero":
                        return axa.get("excessWhenOutpatientIsZero");
                    case "Low":
                        return axa.get("excessWhenOutpatientIsLow");
                    case "Medium":
                        return axa.get("excessWhenOutpatientIsMedium");
                    case "Full":
                        return axa.get("excessWhenOutpatientIsFull");
                }
            case "bupa":
                switch (outpatientOption) {
                    case "Zero":
                        return bupa.get("excessWhenOutpatientIsZero");
                    case "Low":
                        return bupa.get("excessWhenOutpatientIsLow");
                    case "Medium":
                        return bupa.get("excessWhenOutpatientIsMedium");
                    case "Full":
                        return bupa.get("excessWhenOutpatientIsFull");
                }
            case "the exeter":
                switch (outpatientOption) {
                    case "Zero":
                        return exeter.get("excessWhenOutpatientIsZero");
                    case "Low":
                        return exeter.get("excessWhenOutpatientIsLow");
                    case "Medium":
                        return exeter.get("excessWhenOutpatientIsMedium");
                    case "Full":
                        return exeter.get("excessWhenOutpatientIsFull");
                }
            case "vitalityhealth":
                switch (outpatientOption) {
                    case "Zero":
                        return vitality.get("excessWhenOutpatientIsZero");
                    case "Low":
                        return vitality.get("excessWhenOutpatientIsLow");
                    case "Medium":
                        return vitality.get("excessWhenOutpatientIsMedium");
                    case "Full":
                        return vitality.get("excessWhenOutpatientIsFull");
                }
            default:
                throw new RuntimeException("There is no quote from provider "+ provider);
        }
    }
}
