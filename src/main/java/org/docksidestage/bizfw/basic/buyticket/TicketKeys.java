package org.docksidestage.bizfw.basic.buyticket;

public enum TicketKeys {
    OneDayPassport("OneDayPassport"),
    TwoDayPassport("TwoDayPassport"),
    FourDayPassport("FourDayPassport"),
    NightOnlyTwoDayPassport("NightOnlyTwoDayPassport"),
    ;

    public final String name;

    TicketKeys(String name) {
        this.name = name;
    }
}
