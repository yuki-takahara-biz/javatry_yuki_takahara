package org.docksidestage.bizfw.basic.buyticket;

import java.time.LocalTime;

// 値段とallDay・nightOnlyの文字列
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.ONE_DAY_PRICE;
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.TWO_DAY_PRICE;
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.FOUR_DAY_PRICE;
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.NIGHT_ONLY_TWO_DAY_PRICE;
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.TICKET_TIME_ALL_DAY_STRING;
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.TICKET_TIME_NIGHT_ONLY_STRING;

/**
 * チケットの種類を管理するenum。値段・入場可能回数・入場開始時間・入場終了時間を管理する
 * @author takahara
 */
public enum TicketType {

    ONE_DAY(ONE_DAY_PRICE, 1, TICKET_TIME_ALL_DAY_STRING, null, null) //
    , TWO_DAY(TWO_DAY_PRICE, 2, TICKET_TIME_ALL_DAY_STRING, null, null) //
    , FOUR_DAY(FOUR_DAY_PRICE, 4, TICKET_TIME_ALL_DAY_STRING, null, null) //
    , NIGHT_ONLY_TWO_DAY(NIGHT_ONLY_TWO_DAY_PRICE, 2, TICKET_TIME_NIGHT_ONLY_STRING, LocalTime.of(18, 0), LocalTime.of(22, 0));

    private final int price;
    private final int originalEntranceCount;
    private final String ticketTime;
    private final LocalTime availableStartTime;
    private final LocalTime availableEndTime;

    TicketType(int price, int originalEntranceCount, String ticketTime, LocalTime availableStartTime, LocalTime availableEndTime) {
        this.price = price;
        this.originalEntranceCount = originalEntranceCount;
        this.ticketTime = ticketTime;
        this.availableStartTime = availableStartTime;
        this.availableEndTime = availableEndTime;
    }

    /**
     * 入場可能時間に制限があるかどうかを返す関数。
     * @return 入場可能時間に制限があるかどうか
     */
    public boolean hasTimeRestriction() {
        if (availableStartTime != null && availableEndTime != null) {
            return true;
        } else {
            return false;
        }
    }

    public int getPrice() {
        return price;
    }

    public String getTicketTime(){ return ticketTime;}

    public int getOriginalEntranceCount() {
        return originalEntranceCount;
    }

    public LocalTime getAvailableStartTime() {
        return availableStartTime;
    }

    public LocalTime getAvailableEndTime() {
        return availableEndTime;
    }
}
