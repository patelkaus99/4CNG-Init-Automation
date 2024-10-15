package core.domainobjects;

public class QuickQuote {
    private String primaryPostcode;
    private String paymentFrequency;

    public String getPrimaryPostcode() {
        return primaryPostcode;
    }

    public void setPrimaryPostcode(String primaryPostcode) {
        this.primaryPostcode = primaryPostcode;
    }

    public String getPaymentFrequency(){
        return paymentFrequency;
    }

    public void setPaymentFrequency(String paymentFrequency) {
        this.paymentFrequency = paymentFrequency;
    }
}
