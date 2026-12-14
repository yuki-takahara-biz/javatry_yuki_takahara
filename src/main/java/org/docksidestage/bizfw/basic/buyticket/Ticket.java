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

import java.time.LocalTime;

/**
 * @author jflute
 * @author takahara
 */
public class Ticket {

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    private final int displayPrice; // written on ticket, park guest can watch this
    private final int originalEntranceCount; // 初めの入場回数を保存する
    private final String ticketTime; // 一日中利用可能な場合は`allDay`が入り、夜のみの場合は`nightOnly`が入るような変数を用意しました
    private final LocalTime availableStartTime; // 入場開始時刻
    private final LocalTime availableEndTime; // 入場終了時刻

    private boolean isTicketUsedUp; // true means this ticket is unavailable
    private int remainingEntranceCount; //残りの入場回数を減らしていく

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public Ticket(int displayPrice, int originalEntranceCount, String ticketTime, LocalTime availableStartTime,
            LocalTime availableEndTime) {

        this.displayPrice = displayPrice;

        this.originalEntranceCount = originalEntranceCount;
        this.remainingEntranceCount = originalEntranceCount;

        this.ticketTime = ticketTime;

        this.availableStartTime = availableStartTime;
        this.availableEndTime = availableEndTime;
    }

    // ===================================================================================
    //                                                                             In Park
    //                                                                             =======
    // done 現在が夜であるかどうか？って使う人によって変わりますか？ by jflute (2026/11/06)
    // 現実、お客さんが「今夜です、だから入ります」とは言わない。夜かどうかの判断は誰でもできる。
    // なんだったら、受け付ける側がちゃんと「うむ、今夜だな」って判断をするもの。
    // $確かに、なので doInPark() の中で判断するもの。
    // done jflute ↑夜かどうかはTicket側のdoInParkメソッド内で判断するようにしました！
    // TODO takahara 修行++: ただ、それをやると、UnitTestでの動作確認が、UnitTest実行タイミングに左右されて、 (2026/11/06)
    // 入れるケースと入れないケースの両方を器用に確認することがしづらくなってしまう。
    // でも工夫でどうにかしたいところ。
    // done jflute ↑対策法を調査してもいまいちよく分からなかったです🤔ご教授願います🙇
    // #1on1: テストの時だけnow()を差し替えたい、でも引数以外の方法で (2026/11/27)
    // xxxxdoInParkForUnitTest(LocalTime now) はあるけど...
    // これはちょっと本物のpublicメソッドを呼ばないので、100点ではない。
    // step6 にいってからにしましょう。
    /**
     * チケットを使用して入場するためのメソッド。
     * 入場可能な時間帯が決まっているチケット(e.g. nightOnly)は、その時間帯でないと入場できない。
     */
    public void doInPark() {
        if (availableStartTime != null && availableEndTime != null) { // 時間制限のあるチケットだけ判定する
            LocalTime currentTime = LocalTime.now();
            boolean isAvailableTime = !currentTime.isBefore(availableStartTime) && currentTime.isBefore(availableEndTime);
            if (!isAvailableTime) {
                throw new IllegalStateException("This ticket cannot be used now");
            }
        }
        if (isTicketUsedUp) {
            throw new IllegalStateException("Already in park by this ticket");
        } else {
            remainingEntranceCount--;
            if (remainingEntranceCount == 0) {
                isTicketUsedUp = true;
            }
        }
    }

    /**
     * チケットの種類を文字列にして返すメソッド。(e.g. 2-day passport for nightOnly)
     * @return チケットの種類の文字列
     */
    public String showTicket() {
        return originalEntranceCount + "-day passport " + ticketTime;
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                        ========
    /**
     * @return チケットの値段
     */
    public int getDisplayPrice() {
        return displayPrice;
    }

    /**
     * @return デフォルトの入場回数
     */
    public int getOriginalEntranceCount() {
        return originalEntranceCount;
    }

    /**
     * @return 一日中利用可能な場合はallDayが入り、夜のみの場合はnightOnlyが入る
     */
    public String getTicketTime() {
        return ticketTime;
    }

    /**
     * @return チケットを使い切ったかどうか
     */
    public boolean isTicketUsedUp() {
        return isTicketUsedUp;
    }

    /**
     * チケットを使い切ったかを確認するメソッド。
     * @deprecated isTicketUsedUp を使用してください。
     * @return isTicketUsedUp チケットを使い切ったかどうか
     */
    public boolean isAlreadyIn() {
        return isTicketUsedUp;
    }
}
