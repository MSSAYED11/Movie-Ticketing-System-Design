package model;

import java.util.List;

public class Theatre {
    private int theatreId;
    private String name;
    private List<Screen> screens;

    public Theatre(int theatreId, String name, List<Screen> screens) {
        this.theatreId = theatreId;
        this.name = name;
        this.screens = screens;
    }
}