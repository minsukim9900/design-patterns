package creational.singleton.example1;

public class Theme {
    private static Theme instance;
    private String themeColor;

    public Theme() {
        this.themeColor = "Light";
    }

    public static Theme getInstance() {
        if (instance == null) {
            instance = new Theme();
        }

        return instance;
    }

    public String getThemeColor() {
        return themeColor;
    }

    public void setThemeColor(String themeColor) {
        this.themeColor = themeColor;
    }
}
