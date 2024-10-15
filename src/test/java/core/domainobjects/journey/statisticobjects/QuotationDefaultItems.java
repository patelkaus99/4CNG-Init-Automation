package core.domainobjects.journey.statisticobjects;

import java.util.HashMap;

public class QuotationDefaultItems {
    private HashMap<String,HashMap<String,String>> aviva;
    private HashMap<String,HashMap<String,String>> axa;
    private HashMap<String,HashMap<String,String>> bupa;
    private HashMap<String,HashMap<String,String>> exeter;
    private HashMap<String,HashMap<String,String>> vitality;

    public HashMap<String,HashMap<String,String>> getAviva() {
        return aviva;
    }

    public HashMap<String,HashMap<String,String>> getAxa() {
        return axa;
    }

    public HashMap<String,HashMap<String,String>> getBupa() {
        return bupa;
    }

    public HashMap<String,HashMap<String,String>> getExeter() {
        return exeter;
    }

    public HashMap<String,HashMap<String,String>> getVitality() {
        return vitality;
    }

    public HashMap<String, String> getDefaultQuotationItems(String provider,String product) {
        switch(provider.toLowerCase()){
            case "aviva":
                return aviva.get("healthierSolutions");
            case "axa health":
                switch (product){
                    case "inSpire":
                        return axa.get("inSpire");
                    case "Personal Health":
                        return axa.get("personalHealth");
                    case "health-on-line - Health for You":
                        return axa.get("healthForYou");
                }
            case "bupa":
                return bupa.get("bupaByYou");
            case "the exeter":
                return exeter.get("healthPlus");
            case "vitalityhealth":
                return vitality.get("personalHealthCare");
            default:
                throw new RuntimeException("There is no quote from provider "+ provider);
        }
    }
}
