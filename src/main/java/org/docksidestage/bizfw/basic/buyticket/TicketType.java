package org.docksidestage.bizfw.basic.buyticket;

import java.time.LocalTime;

/**
 * チケットの種類を管理するenum。値段・入場可能回数・入場開始時間・入場終了時間を管理する
 * @author takahara
 */
public enum TicketType {

    ONE_DAY(7400, 1, null, null) //
    , TWO_DAY(13200, 2, null, null) //
    , FOUR_DAY(22400, 4, null, null) //
    , NIGHT_ONLY_TWO_DAY(7400, 2, LocalTime.of(18, 0), LocalTime.of(22, 0));

    private final int price;
    private final int originalEntranceCount;
    private final LocalTime availableStartTime;
    private final LocalTime availableEndTime;

    TicketType(int price, int originalEntranceCount, LocalTime availableStartTime, LocalTime availableEndTime) {
        this.price = price;
        this.originalEntranceCount = originalEntranceCount;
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
