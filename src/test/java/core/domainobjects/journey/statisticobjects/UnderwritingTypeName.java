package core.domainobjects.journey.statisticobjects;

public class UnderwritingTypeName {
    private String mori;
    private String fmu;
    private String cmori;
    private String cme;
    private String cpme;
    private String mhd;

    public String getMORI() {
        return mori;
    }

    public String getFMU() {
        return fmu;
    }

    public String getCMORI() {
        return cmori;
    }

    public String getCME() {
        return cme;
    }

    public String getCPME() {
        return cpme;
    }

    public String getMHD() {
        return mhd;
    }

    public String getUnderwritingTypeName(String underwritingTypeShortName) {
        switch(underwritingTypeShortName.toLowerCase()){
            case "mori":
                return getMORI();
            case "fmu":
                return getFMU();
            case "cmori":
                return getCMORI();
            case "cme":
                return getCME();
            case "cpme":
                return getCPME();
            case "mhd":
                return getMHD();
            default:
                throw new RuntimeException("There is no underwriting type short name as "+ underwritingTypeShortName);
        }
    }


}
