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

// #1on1: 業務概念をしっかり見出して実装することが大切、抽象化スキル (2026/11/06)
// そういった言葉スキルがプログラムのデザインの良し悪しに影響する。
// そういう面をフォーカス当てて鍛えていくことで、プログラミング経験浅い人もこれからグンと成長できる。

import java.time.LocalTime;

/**
 * @author jflute
 * @author takahara
 */
public class Ticket {

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    // #1on1: いいね、横のすらすらコメントとても良い (2026/10/23)
    // done takahara originalEntranceCount, ticketTime は final で immutable では by jflute (2026/10/23)
    // done jflute ↑対応しました！
    // そうしていくと、空行の入れる位置と変数の定義順序、ちょっと変えたくなるかもね。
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

        // done takahara パスポートの種類が増えた時、TicketBoothだけじゃなくここも修正忘れないように... by jflute (2026/10/09)
        // というのをやめたい。Ticketクラスでは、パスポートの種類に依存した処理は入れないようにしたい。TicketBoothで完結したい。
        // done jflute 元の実装ではTicketクラス内のコンストラクタで、値段で場合分けして入場可能回数を指定していましたが、それをやめて、
        //  TicketBoothから入場回数のデフォルト値を受け取るような指定にしました。
        this.originalEntranceCount = originalEntranceCount;
        this.remainingEntranceCount = originalEntranceCount;

        // done jflute TicketBoothから利用可能な時間帯（allDay: 一日中、nightOnly: 夜のみ）を受け取るようにしました。
        this.ticketTime = ticketTime;

        // 入場開始時刻・入場終了時刻を受け取るようにしました
        this.availableStartTime = availableStartTime;
        this.availableEndTime = availableEndTime;
    }

    // ===================================================================================
    //                                                                             In Park
    //                                                                             =======
    // done いつから夜？ってのをJavaDocで示さないと呼びにくい by jflute (2026/11/06)
    // done 現在が夜であるかどうか？って使う人によって変わりますか？ by jflute (2026/11/06)
    // 現実、お客さんが「今夜です、だから入ります」とは言わない。夜かどうかの判断は誰でもできる。
    // なんだったら、受け付ける側がちゃんと「うむ、今夜だな」って判断をするもの。
    // $確かに、なので doInPark() の中で判断するもの。
    // done jflute ↑夜かどうかはTicket側のdoInParkメソッド内で判断するようにしました！

    // TODO takahara 修行++: ただ、それをやると、UnitTestでの動作確認が、UnitTest実行タイミングに左右されて、 (2026/11/06)
    // 入れるケースと入れないケースの両方を器用に確認することがしづらくなってしまう。
    // でも工夫でどうにかしたいところ。
    // TODO jflute ↑対策法を調査してもいまいちよく分からなかったです🤔ご教授願います🙇
    // #1on1: テストの時だけnow()を差し替えたい、でも引数以外の方法で (2026/11/27)
    // xxxxdoInParkForUnitTest(LocalTime now) はあるけど...
    // これはちょっと本物のpublicメソッドを呼ばないので、100点ではない。
    // step6 にいってからにしましょう。
    /**
     * チケットを使用して入場するためのメソッド。
     * 入場可能な時間帯が決まっているチケット(e.g. nightOnly)は、その時間帯でないと入場できない。
     */
    public void doInPark() {
        // TODO done takahara night関係ないチケットのときに無駄処理が走ってしまう by jflute (2026/11/27)
        // ↑ 処理の順番を調子しました by Takahara
        // TODO done takahara 定数が使われていない by jflute (2026/11/27)
        // ↑ TICKET_TIME_NIGHT_ONLY_STRING を使う形に直しました（が、後で消しましたので残っていないです。一応to doは残しておきます）by Takahara
        // TODO done takahara 修行++: 18時〜22時が夜という定義、他のNightOnlyで時間が違う場合も対応できるように by jflute (2026/11/27)
        // 少なくとも、共通的なメソッドの中で特定のNightOnlyの定義が入らないようにしたいところ。
        // 少なくとも少なくとも、何時からってデータ的な定義はここに入れ込みたくない。
        // ↑ Ticketクラスで入場開始時刻と終了時刻を管理できるようにし、柔軟に時間を管理できるようにしました！ by Takahara
        if (availableStartTime != null && availableEndTime != null) { // 時間制限のあるチケットだけ判定する
            LocalTime currentTime = LocalTime.now();
            boolean isAvailableTime = !currentTime.isBefore(availableStartTime) && currentTime.isBefore(availableEndTime);
            if (!isAvailableTime) {
                throw new IllegalStateException("This ticket cannot be used now");
            }
        }
        if (isTicketUsedUp) {
            throw new IllegalStateException("Already in park by this ticket: displayedPrice=" + displayPrice);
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
    // done jflute チケットの種類を文字列にして返すメソッド作成しました。
    public String showTicket() {
        return originalEntranceCount + "-day passport " + ticketTime;
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                        ========
    // done TicketBuyResultでの話を思い出して、getterに説明は要らないかなと by jflute (2026/11/06)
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
    };

    // done jflute ticketTimeを返すようなメソッドを追加しました
    /**
     * @return 一日中利用可能な場合はallDayが入り、夜のみの場合はnightOnlyが入る
     */
    public String getTicketTime() {
        return ticketTime;
    };

    /**
     * @return チケットを使い切ったかどうか
     */
    public boolean isTicketUsedUp() {
        return isTicketUsedUp;
    }

    // #1on1: いいね、alreadyInのニュアンスは元の通り (2026/10/23)
    // 入ったことがあるなのか？入り切ったなのか？
    // $alreadyInの名前を変えたくなった
    // いいね、TwoDayができてから、名前が曖昧になった。
    // そういう意味では、変えても構わない。
    // ただ、publicメソッドなので、呼び出し側が多い場合、メソッドまで変えるか？は要検討。
    // なので、内部の変数だけ変えて、publicメソッドはそのままという選択肢もあり。
    // もしくは、正しい名前のメソッドを作って、古い名前のメソッドは非推奨にする。
    // e.g.
    //  @deprecated 曖昧な名前なので、別の isXxxxxxxxUsed() を使ってください。
    // done takahara その観点で、JavaDocの表現がちょっと曖昧 by jflute (2026/10/23)
    // done jflute ↑isAlreadyInをdeprecatedにして、isTicketUsedUpという名称のメソッドを新規に作成し、推奨するようにしました！
    // 1日分だけ使用したのか？使用し切ったのか？が判断できない文言になってる。
    /**
     * チケットを使い切ったかを確認するメソッド。
     * @deprecated isTicketUsedUp を使用してください。
     * @return isTicketUsedUp チケットを使い切ったかどうか
     */
    public boolean isAlreadyIn() {
        return isTicketUsedUp;
    }
}
