/*
 * Copyright 2019-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language
 * governing permissions and limitations under the License.
 */
package org.docksidestage.bizfw.basic.buyticket;

/**
 * @author jflute, takahara
 */
public class TicketBooth {

    // ===================================================================================
    //                                                                          Definition
    //                                                                          ==========
    public static final int ONE_DAY_PRICE = 7400; // when 2019/06/15
    public static final int TWO_DAY_PRICE = 13200;
    public static final int FOUR_DAY_PRICE = 22400;
    public static final int NIGHT_ONLY_TWO_DAY_PRICE = 7400;
    public static final String TICKET_TIME_ALL_DAY_STRING = "allDay";
    public static final String TICKET_TIME_NIGHT_ONLY_STRING = "nightOnly";

    private static final int ONE_DAY_MAX_QUANTITY = 10;
    private static final int TWO_DAY_MAX_QUANTITY = 10;
    private static final int FOUR_DAY_MAX_QUANTITY = 10;
    private static final int NIGHT_ONLY_TWO_DAY_MAX_QUANTITY = 10;

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    private int oneDayQuantity = ONE_DAY_MAX_QUANTITY;
    private int twoDayQuantity = TWO_DAY_MAX_QUANTITY;
    private int fourDayQuantity = FOUR_DAY_MAX_QUANTITY;
    private int nightOnlyTwoDayQuantity = NIGHT_ONLY_TWO_DAY_MAX_QUANTITY;
    private Integer salesProceeds; // null allowed: until first purchase

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public TicketBooth() {
    }

    // ===================================================================================
    //                                                                          Buy Ticket
    //                                                                          ==========
    // you can rewrite comments for your own language by jflute
    // e.g. Japanese
    // /**
    // * 1Dayパスポートを買う、パークゲスト用のメソッド。
    // * @param handedMoney パークゲストから手渡しされたお金(金額) (NotNull, NotMinus)
    // * @throws TicketSoldOutException ブース内のチケットが売り切れだったら
    // * @throws TicketShortMoneyException 買うのに金額が足りなかったら
    // */
    /**
     * パークの来園者に対してチケット購入結果を返すメソッド。
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @param ticketType チケット種別
     * @throws TicketSoldOutException When ticket in booth is sold out.
     * @throws TicketShortMoneyException When the specified money is short for purchase.
     * @return チケット購入結果
     */
    // TODO takahara 修行++: publicメソッドで、int と String の二つ引数でチケットの種類を指定する方式... by jflute (2026/11/27)
    // 間違った組み合わせを入れるとassertで落とされるわけだど...そもそも間違った組み合わせを指定できないようにしたい。
    //  e.g. buyPassport(10000, 3, "allDay");
    // 間違った組み合わせだったらコンパイルエラーになるように、もしくは、そもそもそれが選べないようにするとか。
    // 元々のbuyOneDayPassport(), buyTwoDayPassport()のメソッドでチケット種別を選ぶ方式だったら、
    // この問題は解決されていた。それらbuyメソッドは、正しい組み合わせだけを確実に提供する仕組みだった。
    // メニュー表みたいな役割をしていた。
    // でも修行として、復活させないでどうにかしましょう(^^
    //
    // TODO jflute ↑enumを使用して対処するようにしました！ by takahara
    // #1on1: enumをしっかり使いこなすことで世界がガラリと変わりそう (2026/12/11)
    public TicketBuyResult buyPassport(int handedMoney, TicketType ticketType) {
        assertQuantityEnough(ticketType);
        assertHandedMoneyEnough(handedMoney, ticketType);

        int price = ticketType.getPrice();
        subtractQuantity(ticketType);
        addSalesProceeds(price);

        int change = handedMoney - price;
        Ticket ticket  = new Ticket(ticketType);
        return new TicketBuyResult(change, ticket);
    }

    /**
     * チケットの数量が十分かどうかを確かめるメソッド。
     * @param ticketType チケット種別
     */
    private void assertQuantityEnough(TicketType ticketType) {
        int quantity = 0;
        int originalEntranceCount = ticketType.getOriginalEntranceCount();
        String ticketTime = ticketType.getTicketTime();

        if (ticketTime.equals(TICKET_TIME_ALL_DAY_STRING)) {
            if (originalEntranceCount == 1) {
                quantity = oneDayQuantity;
            } else if (originalEntranceCount == 2) {
                quantity = twoDayQuantity;
            } else if (originalEntranceCount == 4) {
                quantity = fourDayQuantity;
            }
        } else if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING)) {
            if (originalEntranceCount == 2) {
                quantity = nightOnlyTwoDayQuantity;
            }
        }
        if (quantity <= 0) {
            throw new TicketSoldOutException("Sold out");
        }
    }

    /**
     * 渡されたお金が、入場回数・チケットタイプに照らして十分あるかを確認するメソッド
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @param ticketType チケット種別
     */
    private void assertHandedMoneyEnough(int handedMoney, TicketType ticketType) {
        if (handedMoney < ticketType.getPrice()){
            throw new TicketShortMoneyException("お金が足りません😭");
        }
    }

    /**
     * 特定のチケットの数を1つ減らすメソッド
     * @param ticketType チケット種別
     */
    private void subtractQuantity(TicketType ticketType) {
        int originalEntranceCount = ticketType.getOriginalEntranceCount();
        String ticketTime = ticketType.getTicketTime();
        if (ticketTime.equals(TICKET_TIME_ALL_DAY_STRING)) {
            if (originalEntranceCount == 1) {
                oneDayQuantity--;
            } else if (originalEntranceCount == 2) {
                twoDayQuantity--;
            } else if (originalEntranceCount == 4) {
                fourDayQuantity--;
            }
        } else if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING)) {
            if (originalEntranceCount == 2) {
                nightOnlyTwoDayQuantity--;
            }
        }
    }

    /**
     * 売上に今回のチケット代金を加算するメソッド
     * @param price 今回売れたチケットの代金
     */
    private void addSalesProceeds(int price) {
        if (salesProceeds != null) {
            salesProceeds += price;
        } else {
            salesProceeds = price;
        }
    }

    public static class TicketTimeAndOriginalEntranceCountIncorrectException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        public TicketTimeAndOriginalEntranceCountIncorrectException(String msg) {
            super(msg);
        }
    }

    public static class TicketSoldOutException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        public TicketSoldOutException(String msg) {
            super(msg);
        }
    }

    public static class TicketShortMoneyException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        public TicketShortMoneyException(String msg) {
            super(msg);
        }
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    /**
     * 特定のチケットの数を返すメソッド
     * @param ticketType チケット種別
     * @return チケットの数
     */
    public int getQuantity(TicketType ticketType) {
        int originalEntranceCount = ticketType.getOriginalEntranceCount();
        String ticketTime = ticketType.getTicketTime();
        if (ticketTime.equals(TICKET_TIME_ALL_DAY_STRING)) {
            if (originalEntranceCount == 1) {
                return oneDayQuantity;
            }
            if (originalEntranceCount == 2) {
                return twoDayQuantity;
            }
            if (originalEntranceCount == 4) {
                return fourDayQuantity;
            }
        } else if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING) && originalEntranceCount == 2) {
            return nightOnlyTwoDayQuantity;
        }
        throw new TicketTimeAndOriginalEntranceCountIncorrectException("チケットの量を取得できませんでした");
    }

    /**
     * @return 利益の総数
     */
    public Integer getSalesProceeds() {
        return salesProceeds;
    }
}
