package core.enums;

public enum EndPoint {
    LOGIN_PAGE("/login"),
    REGISTRATION_PAGE("/register"),
    ADD_LEAD_PAGE("/leads/add"),
    MANAGE_LEAD_PAGE("/leads");

    public final String url;

    EndPoint(String url) {
        this.url = url;
    }
}
