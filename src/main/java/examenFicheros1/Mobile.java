package examenFicheros1;

public class Mobile {
    //mobileBrand,mobileModel,mobileOS,mobileRelease,mobilePrice
    private String mobileBrand;
    private String mobileModel;
    private String mobileOS;
    private int mobileRelease;
    private double mobilePrice;

    public Mobile(String mobileBrand, String mobileModel, String mobileOS, int mobileRelease, double mobilePrice) {
        this.mobileBrand = mobileBrand;
        this.mobileModel = mobileModel;
        this.mobileOS = mobileOS;
        this.mobileRelease = mobileRelease;
        this.mobilePrice = mobilePrice;
    }

    public String getMobileBrand() {
        return mobileBrand;
    }

    public void setMobileBrand(String mobileBrand) {
        this.mobileBrand = mobileBrand;
    }

    public String getMobileModel() {
        return mobileModel;
    }

    public void setMobileModel(String mobileModel) {
        this.mobileModel = mobileModel;
    }

    public String getMobileOS() {
        return mobileOS;
    }

    public void setMobileOS(String mobileOS) {
        this.mobileOS = mobileOS;
    }

    public int getMobileRelease() {
        return mobileRelease;
    }

    public void setMobileRelease(int mobileRelease) {
        this.mobileRelease = mobileRelease;
    }

    public double getMobilePrice() {
        return mobilePrice;
    }

    public void setMobilePrice(double mobilePrice) {
        this.mobilePrice = mobilePrice;
    }

    @Override
    public String toString() {
        String sPrice;
        return super.toString();
    }
}
