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
package org.docksidestage.javatry.basic;

import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.FOUR_DAY_PRICE;
//TODO jflute チケットの値段と"allDay"・"nightOnly"の文字列をTicketBoothから取得するようにしました！
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.ONE_DAY_PRICE;
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.TICKET_TIME_ALL_DAY_STRING;
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.TICKET_TIME_NIGHT_ONLY_STRING;
import static org.docksidestage.bizfw.basic.buyticket.TicketBooth.TWO_DAY_PRICE;

import org.docksidestage.bizfw.basic.buyticket.Ticket;
import org.docksidestage.bizfw.basic.buyticket.TicketBooth;
import org.docksidestage.bizfw.basic.buyticket.TicketBooth.TicketShortMoneyException;
import org.docksidestage.bizfw.basic.buyticket.TicketBuyResult;
import org.docksidestage.unit.PlainTestCase;

/**
 * The test of class. <br>
 * Operate exercise as Javadoc. If it's question style, write your answer before test execution. <br>
 * (javadocの通りにエクササイズを実施。質問形式の場合はテストを実行する前に考えて答えを書いてみましょう) <br>
 * 
 * If ambiguous requirement exists, you can determine specification that seems appropriate. <br>
 * (要件が曖昧なところがあれば、適切だと思われる仕様を決めても良いです)
 * 
 * @author jflute
 * @author takahara
 */

public class Step05ClassTest extends PlainTestCase {

    // ===================================================================================
    //                                                                          How to Use
    //                                                                          ==========
    /**
     * What string is sea variable at the method end? <br>
     * (メソッド終了時の変数 sea の中身は？)
     */
    public void test_class_howToUse_basic() {
        TicketBooth booth = new TicketBooth();
        booth.buyPassport(ONE_DAY_PRICE, 1, TICKET_TIME_ALL_DAY_STRING);
        int sea = booth.getQuantity(1, TICKET_TIME_ALL_DAY_STRING);
        log(sea); // your answer? => 9
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_overpay() {
        TicketBooth booth = new TicketBooth();
        booth.buyPassport(10000, 1, TICKET_TIME_ALL_DAY_STRING);
        Integer sea = booth.getSalesProceeds();
        log(sea); // your answer? => 10000 (初回購入時はsalesProceedsがnullなのでsalesProceeds = handedMoney)
        // （注）後のエクササイズでTicketBooth.javaを修正したため現在は7400になります
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_nosales() {
        TicketBooth booth = new TicketBooth();
        Integer sea = booth.getSalesProceeds();
        log(sea); // your answer? => null (初期値のままだから)
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_wrongQuantity() {
        Integer sea = doTest_class_ticket_wrongQuantity();
        log(sea); // your answer? => 9 (quantityが0でない時は常にquantityが-1される)
        // （注）後のエクササイズでTicketBooth.javaを修正したため現在は10になります
    }

    private Integer doTest_class_ticket_wrongQuantity() {
        TicketBooth booth = new TicketBooth();
        int handedMoney = 7399;
        try {
            booth.buyPassport(handedMoney, 1, TICKET_TIME_ALL_DAY_STRING);
            fail("always exception but none");
        } catch (TicketShortMoneyException continued) {
            log("Failed to buy one-day passport: money=" + handedMoney, continued);
        }
        return booth.getQuantity(1, TICKET_TIME_ALL_DAY_STRING);
    }

    // ===================================================================================
    //                                                                           Let's fix
    //                                                                           =========
    /**
     * Fix the problem of ticket quantity reduction when short money. (Don't forget to fix also previous exercise answers) <br>
     * (お金不足でもチケットが減る問題をクラスを修正して解決しましょう (以前のエクササイズのanswerの修正を忘れずに))
     */
    public void test_class_letsFix_ticketQuantityReduction() {
        Integer sea = doTest_class_ticket_wrongQuantity();
        log(sea); // should be max quantity, visual check here
    }

    /**
     * Fix the problem of sales proceeds increased by handed money. (Don't forget to fix also previous exercise answers) <br>
     * (受け取ったお金の分だけ売上が増えていく問題をクラスを修正して解決しましょう (以前のエクササイズのanswerの修正を忘れずに))
     */
    public void test_class_letsFix_salesProceedsIncrease() {
        TicketBooth booth = new TicketBooth();
        booth.buyPassport(10000, 1, TICKET_TIME_ALL_DAY_STRING);
        Integer sea = booth.getSalesProceeds();
        log(sea); // should be same as one-day price, visual check here
    }
    // #1on1: バグの種類 (2026/10/09)
    //
    // o お金不足でもチケットが減る問題: 複数行の流れのバグ
    //  → ちゃんと業務的な流れをみていないと気づかない
    //  → しかも、異常ケースが発生しないと、バグが顕在化しないので、テストでも見つけづらい
    //  → 実務だと、もっと複雑な構造になってたりで、流れがわかりにくくなってる可能性も
    //
    // o 受け取ったお金の分だけ売上が増えていく問題: 単行のロジックのバグ
    //  → まあまあ見つけやすい、一行だけフォーカスして見ればああって気づきやすい
    //
    // 流れのバグの方は、なかなかやっかい。意識してないとスルーしがち。
    // 実装者としては、流れのバグがないかを自己レビューでしっかり。
    // レビューワーとしては、流れのバグがないかを意識してコードを見てあげる。(業務理解も必要)
    //
    //
    // 一方で、単行でも変数名次第ではわかりにくいバグになることも。
    // もし、handedMoney が money だったら...見つけにくくなる。
    // そう考えると、変数名って大事。変数名次第で、バグの見つけやすさが変わる。

    /**
     * Make method for buying two-day passport (price is 13200). (which can return change as method return value)
     * (TwoDayPassport (金額は13200) も買うメソッドを作りましょう (戻り値でお釣りをちゃんと返すように))
     */
    public void test_class_letsFix_makeMethod_twoday() {
        // uncomment after making the method
        TicketBooth booth = new TicketBooth();
        int money = TWO_DAY_PRICE + 800; // 多めにお金を渡す
        TicketBuyResult result = booth.buyPassport(money, 2, TICKET_TIME_ALL_DAY_STRING);
        Integer sea = booth.getSalesProceeds() + result.getChange();
        log(sea); // should be same as money

        // and show two-day passport quantity here
        int quantity = booth.getQuantity(2, TICKET_TIME_ALL_DAY_STRING);
        log(quantity);
    }

    /**
     * Recycle duplicate logics between one-day and two-day by e.g. private method in class. (And confirm result of both before and after) <br>
     * (OneDayとTwoDayで冗長なロジックがあったら、クラス内のprivateメソッドなどで再利用しましょう (修正前と修正後の実行結果を確認))
     */
    public void test_class_letsFix_refactor_recycle() {
        TicketBooth booth = new TicketBooth();
        booth.buyPassport(10000, 1, TICKET_TIME_ALL_DAY_STRING);
        log(booth.getQuantity(1, TICKET_TIME_ALL_DAY_STRING), booth.getSalesProceeds()); // should be same as before-fix
    }

    // done jfulte noniwa 以下からチェックをお願いします🙇
    // 一応、フルートという単語 flute
    // Eclipseをひたすら吹いていた。

    // ===================================================================================
    //                                                                           Challenge
    //                                                                           =========
    /**
     * Now you cannot get ticket if you buy one-day passport, so return Ticket class and do in-park. <br>
     * (OneDayPassportを買ってもチケットをもらえませんでした。戻り値でTicketクラスを戻すようにしてインしましょう)
     */
    public void test_class_moreFix_return_ticket() {
        // uncomment out after modifying the method
        TicketBooth booth = new TicketBooth();
        TicketBuyResult result = booth.buyPassport(10000, 1, TICKET_TIME_ALL_DAY_STRING);
        Ticket ticket = result.getTicket();
        log(ticket.getDisplayPrice()); // should be same as one-day price
        log(ticket.isTicketUsedUp()); // should be false
        ticket.doInPark();
        log(ticket.isTicketUsedUp()); // should be true
    }

    /**
     * Now also you cannot get ticket if two-day passport, so return class that has ticket and change. <br>
     * (TwoDayPassportもチケットをもらえませんでした。チケットとお釣りを戻すクラスを作って戻すようにしましょう)
     */
    public void test_class_moreFix_return_whole() {
        // uncomment after modifying the method
        TicketBooth booth = new TicketBooth();
        int handedMoney = 20000;
        TicketBuyResult buyResult = booth.buyPassport(handedMoney, 2, TICKET_TIME_ALL_DAY_STRING);
        Ticket twoDayPassport = buyResult.getTicket();
        int change = buyResult.getChange();
        log(twoDayPassport.getDisplayPrice() + change); // should be same as money
    }

    /**
     * Now you can use only one in spite of two-day passport, so fix Ticket to be able to handle plural days. <br>
     * (TwoDayPassportなのに一回しか利用できません。複数日数に対応できるようにTicketを修正しましょう)
     */
    public void test_class_moreFix_usePluralDays() {
        // your confirmation code here
        TicketBooth booth = new TicketBooth();
        int handedMoney = 20000;
        TicketBuyResult buyResult = booth.buyPassport(handedMoney, 2, TICKET_TIME_ALL_DAY_STRING);
        Ticket twoDayPassport = buyResult.getTicket();
        // 1回目の使用
        twoDayPassport.doInPark();
        log("1回目の入場完了");
        // 2回目の使用
        twoDayPassport.doInPark();
        log("2回目の入場完了");
        // 3回目の使用（IllegalStateExeptionが出るはず）
        twoDayPassport.doInPark();
        log("3回目の入場完了(このメッセージは出ないはず！)");
    }

    /**
     * Accurately determine whether type of bought ticket is two-day passport or not by if-statement. (fix Ticket classes if needed) <br>
     * (買ったチケットの種別がTwoDayPassportなのかどうかをif文で正確に判定してみましょう。(必要ならTicketクラスたちを修正))
     */
    public void test_class_moreFix_whetherTicketTime() {
        // uncomment when you implement this exercise
        TicketBooth booth = new TicketBooth();
        TicketBuyResult oneDayBuyResult = booth.buyPassport(10000, 1, TICKET_TIME_ALL_DAY_STRING);
        Ticket oneDayPassport = oneDayBuyResult.getTicket();
        showTicketIfNeeds(oneDayPassport);
        TicketBuyResult twoDayBuyResult = booth.buyPassport(13200, 2, TICKET_TIME_ALL_DAY_STRING);
        Ticket twoDayPassport = twoDayBuyResult.getTicket();
        showTicketIfNeeds(twoDayPassport);
    }

    // uncomment when you implement this exercise
    private void showTicketIfNeeds(Ticket ticket) {
        // done takahara 金額判定はヤバイ by jflute (2026/10/09)
        // done flute 直しました！
        // done 修行++: これって、キリないですよね？チケット種別の要素(軸)が増えない保証はない by jflute (2026/11/06)
        // e.g. 2日でallDayだけど、ご飯食べ放題というチケットを作るかもしれない
        // なので、そういう軸が増えても、修正が要らないif文にしたいところ。
        // done jflute ↑showTicketメソッドをTicketクラスに用意して、チケットの種別を文字列に結合して返すようにしました！
        //
        // TODO takahara allDayとかと同じでスペルミスを防ぐために、定数利用したいところ by jflute (2026/11/27)
        // と思ったけど、定数ではなかったので無理だった。。。
        // 要素(軸)をshowTicket()に隠蔽しているのはGood。
        // 一方で、showTicket()の文字列フォーマットに依存してしまっている。
        // 同じ文字列表現を確実に作れるという保証が欲しい。
        // e.g. ダミーチケットインスタンスを作る方式
        //  if (ticket.showTicket().equals(new Ticket(-1, 2, "allDay").showTicket()) {
        // とすれば、保証はされる。強引ではあるが、まだこっちの方がマシ。
        // ただ強引なので、やるとしたら...TicketExpressionGenerator って別のクラスを作って...
        // public String generateTicketExp(int originalEntranceCount, int ticketTime) {
        //     return originalEntranceCount + "-day passport " + ticketTime;
        // }
        // e.g. 文字列生成ロジックを共有方式
        //  if (ticket.showTicket().equals(new TicketExpressionGenerator(2, "allDay").generateTicketExp()) {
        //  // ↑showTicket()自体もTicketExpressionGeneratorを使うように実装する。
        // もし将来、要素(軸)が増えたら、Generatorの引数が増えるけどコンパイルエラーで気付ける。
        // (要素(軸)を列挙したifの実装のときだったら、これが気付けなかったので、それよりはだいぶ進歩)
        //
        // ちなみに、スペルミスだけの話じゃなく、"2-day passport allDay" 方式だと、
        // 要素(軸)が増えたときの自動追従がやっぱり効かないので、キリない問題が解決してない。
        //
        if (ticket.showTicket().equals("2-day passport allDay")) { // write determination for two-day passport
            log("two-day passport");
        } else {
            log("other");
        }
    }

    // ===================================================================================
    //                                                                           Good Luck
    //                                                                           =========
    /**
     * Fix it to be able to buy four-day passport (price is 22400). <br>
     * (FourDayPassport (金額は22400) のチケットも買えるようにしましょう)
     */
    public void test_class_moreFix_wonder_four() {
        // TODO takahara 修行++: チケット種別が増えた時、if文の修正3つを1箇所にしたいところ by jflute (2026/11/06)
        // 今だと、ifが3箇所 + PRICE定義で1箇所 = 4箇所の修正が必要になっている。
        // #1on1: それからさらに6箇所になった (2026/11/27)
        // hint1: 6箇所全部同じ質のものではなく、4箇所と2箇所と分かれる。 (2026/11/27)
        // 2箇所というのは、getQuantity() と assertQuantityEnough() になる。
        // 4箇所と2箇所で、別の解決になる。(若干関連はするが、独立して解決はできる)
        // なので、4箇所の方だけでまずif文なくしをやることは可能。
        // 一方で、2箇所の方だけでも可能ではあるが、それは100点のものではない。

        // your confirmation code here
        TicketBooth booth = new TicketBooth();
        // done 突然、高すぎない？TicketBoothの定数定義を使えたらこういうことも起きない by jflute (2026/11/06)
        TicketBuyResult buyResult = booth.buyPassport(FOUR_DAY_PRICE, 4, TICKET_TIME_ALL_DAY_STRING);
        Ticket fourDayPassport = buyResult.getTicket();
        // 1回目の使用
        for (int i = 0; i < 4; i++) {
            fourDayPassport.doInPark();
            log((i + 1) + "回目の入場完了");
        }
        // ここでIllegalStateExeptionが出てくるはず
        fourDayPassport.doInPark();
    }

    /**
     * Fix it to be able to buy night-only two-day passport (price is 7400), which can be used at only night. <br>
     * (NightOnlyTwoDayPassport (金額は7400) のチケットも買えるようにしましょう。夜しか使えないようにしましょう)
     */
    public void test_class_moreFix_wonder_night() {
        // your confirmation code here
        TicketBooth booth = new TicketBooth();
        TicketBuyResult buyResult = booth.buyPassport(ONE_DAY_PRICE, 2, TICKET_TIME_NIGHT_ONLY_STRING);
        Ticket nightOnlyTwoDayPassport = buyResult.getTicket();

        nightOnlyTwoDayPassport.doInPark(); // ここは正常に動作するはず
        nightOnlyTwoDayPassport.doInPark(); // ここは正常に動作するはず
        nightOnlyTwoDayPassport.doInPark(); // ここでエラーになるはず
    }

    // ===================================================================================
    //                                                                         Bonus Stage
    //                                                                         ===========
    /**
     * Refactor the code to the best readable code you can think of. <br>
     * (自分の中で思う最高に可読性の高いコードにリファクタリングしてみましょう)
     */
    public void test_class_moreFix_yourRefactoring() {
        // your confirmation code here
        // チケット購入→使用の流れのコードを動かしてみる
        TicketBooth booth = new TicketBooth();
        int handedMoney = 20000;
        TicketBuyResult buyResult = booth.buyPassport(handedMoney, 2, TICKET_TIME_ALL_DAY_STRING);
        Ticket ticket = buyResult.getTicket();
        // done unusedな変数が残ってる by jflute (2026/11/06)
        log("display price: " + ticket.getDisplayPrice());
        log("change: " + buyResult.getChange());
        log("original entrance count: " + ticket.getOriginalEntranceCount());
        log("ticket time: " + ticket.getTicketTime());
        log("already in: " + ticket.isTicketUsedUp());
        ticket.doInPark();
        ticket.doInPark(); // all dayのチケットは夜でも入れるような仕様にした
    }

    /**
     * Write intelligent Javadoc comments seriously on the public classes/constructors/methods of the Ticket class. <br>
     * (Ticketクラスのpublicなクラス/コンストラクター/メソッドに、気の利いたJavaDocコメントを本気で書いてみましょう) <br>
     * <br>
     * Seriously → With the intention that the Ticket class (for example) becomes open source and is used by hundreds of people. <br>
     * (本気で → Ticketクラスが(例えば)オープンソースになって何百人の人から利用される想定のつもりで。)
     */
    public void test_class_moreFix_yourSuperJavaDoc() {
        // your confirmation code here
        // done jflute 課題の内容がjavaDocの記述なので、（動作するかどうかというよりは）メソッドにカーソルを当てた時に説明が出てくるかを見ていただきたいです。
        // チケット購入→使用の流れのコードを動かしてみる
        TicketBooth booth = new TicketBooth();
        int handedMoney = 20000;
        TicketBuyResult buyResult = booth.buyPassport(handedMoney, 2, TICKET_TIME_ALL_DAY_STRING);
        Ticket ticket = buyResult.getTicket();
        log("display price: " + ticket.getDisplayPrice());
        log("change: " + buyResult.getChange());
        log("original entrance count: " + ticket.getOriginalEntranceCount());
        log("ticket time: " + ticket.getTicketTime());
        log("already in: " + ticket.isTicketUsedUp());
        ticket.doInPark();
        ticket.doInPark(); // all dayのチケットは夜でも入れるような仕様にした
    }

    // ===================================================================================
    //                                                                         Devil Stage
    //                                                                         ===========
    // #1on1: ここはがっつりリファクタリングになるから、その前に色々ととぅどぅを解消しておいたほうが良い (2026/11/06)
    /**
     * If your specification is to share inventory (quantity) between OneDay/TwoDay/...,
     * change the specification to separate inventory for each OneDay/TwoDay/.... <br>
     * (もし、OneDay/TwoDay/...で在庫(quantity)を共有する仕様になってたら、
     * OneDay/TwoDay/...ごとに在庫を分ける仕様に変えてみましょう)
     */
    public void test_class_moreFix_zonedQuantity() {
        // your confirmation code here
        TicketBooth booth = new TicketBooth();
        int handedMoney = 20000;
        TicketBuyResult buyResult = booth.buyPassport(handedMoney, 2, TICKET_TIME_ALL_DAY_STRING);
        Ticket ticket = buyResult.getTicket();
        log("display price: " + ticket.getDisplayPrice());
        log("change: " + buyResult.getChange());
        log("original entrance count: " + ticket.getOriginalEntranceCount());
        log("ticket time: " + ticket.getTicketTime());
        log("already in: " + ticket.isTicketUsedUp());
        ticket.doInPark();
        ticket.doInPark();
    }
    
    // TODO takahara step6のコメントアウトを戻しておいてください by jflute (2026/12/11)
}
