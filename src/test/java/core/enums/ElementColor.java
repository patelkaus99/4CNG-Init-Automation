package core.enums;

public enum ElementColor {
    SELECTED_TAB_LABEL("#00272E"),
    SELECTED_TAB_BACKGROUND("#00272E"),
    SELECTED_TOGGLE_SWITCH_BACKGROUND("#197DA4"),
    UNSELECTED_TAB_LABEL("000000"),
    UNSELECTED_BACKGROUND("000000");

    public final String color;

    ElementColor(String color) {
        this.color = color;
    }
}