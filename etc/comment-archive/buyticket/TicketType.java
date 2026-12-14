package org.docksidestage.bizfw.basic.buyticket;

import java.time.LocalTime;

// #1on1: enumの仕組み (2026/12/11)
// int sea = 7; // 7 (実値) → プリミティブ型
// String land = new String("mystic"); // 住所 (Stringインスタンスへのアドレス) → オブジェクト型
// TicketType piari = TicketType.ONE_DAY; // 住所 (TicketTypeのインスタンスへのアドレス) → オブジェクト型
// どっちもオブジェクト型。classもenumも。
// Javaのenumは2005年くらいから。Javaは1995年から。
/*
public class TradTicketType {
    public static final TradTicketType ONE_DAY = new TradTicketType(7400, ...);
    public static final TradTicketType TWO_DAY = new TradTicketType(13200, ...);
    ...
    private TradTicketType() { // 野良のインスタンスを作らせないために
    }
}

if (ticket.getTicketType() == TradTicketType.ONE_DAY) { // 使い勝手がenumと同じ
}
if (new TradTicketType(7400...oneDay) == TradTicketType.ONE_DAY) { // false
    // アドレスを比較している
}
 */
// そうすることで、インスタンス限定型クラスとも言える状態になって、
// ONE_DAYのインスタンスは世の中に一つしかないということが保証される。
// インスタンスの存在そのものが識別子になっている。
// インスタンスの存在そのものってのは、つまりアドレス。
//
// レールの敷かれたクラスだけど、クラスはクラスなので、
// 普通にインスタンス変数も定義できるし、普通にメソッドも定義できる。
// 使うときも普通のクラスのように使うことができる。
//
// これを踏まえて、他の言語のenumとかも見てみると、違いが理解しやすくなる。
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
