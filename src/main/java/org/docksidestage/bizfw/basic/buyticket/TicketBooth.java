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

// done takahara JavaDocコメント、せっかくなのでauthorを追加しましょう by jflute (2026/10/09)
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
    private static final LocalTime NIGHT_ONLY_START_TIME = LocalTime.of(18, 0); // この時刻を含む
    private static final LocalTime NIGHT_ONLY_END_TIME = LocalTime.of(22, 0); // この時刻を含まない

    private static final int ONE_DAY_MAX_QUANTITY = 10;
    private static final int TWO_DAY_MAX_QUANTITY = 10;
    private static final int FOUR_DAY_MAX_QUANTITY = 10;
    private static final int NIGHT_ONLY_TWO_DAY_MAX_QUANTITY = 10;

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    // done takahara インスタンス変数はアンスコつなぎじゃなくキャメルケースでOK by jflute (2026/11/27)
    // e.g. one_day_quantity → oneDayQuantity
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
    // done takahara 戻り値を追加したので、JavaDocにも追加しましょう by jflute (2026/10/09)
    // done jflute JavaDocを書きました！
    // (日本語でOK)
    // done takahara JavaDoc, 戻り値の説明、@returnを追加でお願いします by jflute (2026/10/23)
    // done takahara すでに "Buy one-day passport" ではない。 by jflute (2026/10/23)
    // done takahara もし、ticketTypeに allDoy (おーるどい) と間違い指定されてもある程度動いちゃう by jflute (2026/10/23)
    // done takahara 修行++: originalEntranceCount が int で間違った値を入れることができちゃう。 by jflute (2026/10/23)
    // done jflute ↑最初にassertTicketTypeAndOriginalEntranceCountCorrectを実行することで確認するようにしました！
    // これ本当はどうにかしたい。(とはいえ、元々のbuyOneDay...()方式に戻すのはアレなので今のままでどうにか)
    // 一方で、元々のbuyOneDay...()方式の特徴も改めて知ることができた。
    /**
     * パークの来園者に対してチケット購入結果を返すメソッド。
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @param originalEntranceCount 何日利用できるチケットか
     * @param ticketTime 利用可能な時間帯。終日利用はallDay、夜のみ利用はnightOnly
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
    // TODO jflute ↑enumを使用してどうにかしたいと思っています!🤔ちょっと作業に時間がかかりそうなので再来週までの課題とさせてください🙇 by takahara
    // #1on1: enumをしっかり使いこなすことで世界がガラリと変わりそう (2026/12/11)
    public TicketBuyResult buyPassport(int handedMoney, int originalEntranceCount, String ticketTime) {
        // done 変数宣言は、メソッドの先頭じゃなくてもOK。使う場面で宣言でOK。 by jflute (2026/11/06)
        // できるだけスコープは短くしたいところ。(可読性のために)

        // done jflute メソッド名が長すぎるかもしれないのですがこのような場合の命名方法が知りたいです🙇
        // #1on1: ticketTypeとoriginalEntranceCountを包含した抽象概念はないか？ (2026/11/06)
        // $チケットの種別、でも ticketType って使っちゃってる。
        // allDay/nightOnlyがチケット種別って呼ぶのがちょっと抽象度違いなのでは？
        // そっちを直して、チケット種別という抽象概念を取り戻して、それを使ったら？
        // チケット種別ぐらいの抽象度であれば、何やってるのか？って疑問にもなりにくいかなと。
        // (ちなみに、jfluteは、GuestUseRequirement ってのも思いついたりした)
        // 今の時代は、文脈でプログラミングをしていくので、抽象化力が求められる。
        // done ↑というように直してみましょう by jflute (2026/11/06)
        // done jflute ↑直しました！TICKET_TYPE_ALL_DAY_STRING / ...NIGHT_ONLY_STRING という変数を用意して、
        //  それぞれに文字列を格納して利用するようにしました。
        // #1on1: andの左右の抽象度がおかしかったからへんだったけど、粒度合ったのでわかりやすくなった (2026/11/27)
        // これ以上は抽象化できないし、しない方がいいかも。
        // これを assertTicketTypeCorrect() ってしてもわかりにくくなるので、
        // ここはベタッと直感性を重視してandつなぎで良いのかなと。
        // もし増えたら、e.g. assertTicketTypeElementRelationshipCorrect() ???
        assertTicketTimeAndOriginalEntranceCountCorrect(originalEntranceCount, ticketTime);
        assertQuantityEnough(originalEntranceCount, ticketTime);
        assertHandedMoneyEnough(handedMoney, originalEntranceCount, ticketTime);

        // done takahara priceインスタンス変数をメソッド内解決するか？buyで管理するか？ by jflute (2026/11/27)
        // どっちかに寄せたほうがわかりやすいかなってところ。
        // A. addSalesProceeds(), calculateChange()って完全に利用箇所もメソッド内に閉じさせるのか？
        // B. price = calculatePrice() とかにして、変数の扱いはbuyで全部見えるようにするか？
        // インスタンス変数は共有変数として便利なんだけど、その分追いづらくなるので使い方のポリシーは一貫性があった方が良い。
        // ↑ Bの方を採用しました！ by Takahara
        // #1on1: インスタンス変数方式だったときの、マルチスレッド対応のお話 (2026/12/11)
        // インスタンス変数は、インスタンスとライフサイクルが同じデータのときに使うのが良い。
        // (このpriceは、呼び出し単位で変わっていくるものなので、インスタンス単位ではない)
        int price = calculatePrice(originalEntranceCount, ticketTime);
        subtractQuantity(originalEntranceCount, ticketTime);
        addSalesProceeds(price);

        int change = handedMoney - price;
        Ticket ticket;
        if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING)) {
            ticket = new Ticket(price, originalEntranceCount, ticketTime, NIGHT_ONLY_START_TIME, NIGHT_ONLY_END_TIME);
        } else {
            ticket = new Ticket(price, originalEntranceCount, ticketTime, null, null);
        }
        return new TicketBuyResult(change, ticket);
    }

    // #1on1: 一応選択肢として、前の人が買って終了したタイミングで初期化するやり方もある。 (2026/11/06)
    // そっちができるのであれば、一番世話ない。購入の間のときも持たないことになるので想定外の間違い起きにくい。
    /* e.g.
    try {
        return new TicketBuyResult(change, ticket);
    } finally {
        initializePreviousBuyResult();
    }
     */
    // 一方で、別の処理がpriceを使ってしまってゴミが残ったりするとイヤってのもあるので、
    // 最初の時点でinitializeするのも悪くはない。なんだったら両方呼んじゃうってのもアリ。

    // done takahara javadoc, チケット種別じゃなくて利用可能な時間帯 by jflute (2026/11/27)
    /**
     * 利用可能な時間帯と入場回数が、販売可能な組み合わせであることを確認する。
     * @param ticketTime 利用可能な時間帯（allDay または nightOnly）
     * @param originalEntranceCount チケットの初期入場回数
     * @throws TicketTimeAndOriginalEntranceCountIncorrectException 利用可能な時間帯と入場回数の組み合わせが不正な場合
     */
    private void assertTicketTimeAndOriginalEntranceCountCorrect(int originalEntranceCount, String ticketTime) {
        if (ticketTime.equals(TICKET_TIME_ALL_DAY_STRING)) {
            if (originalEntranceCount == 1) {
                return;
            } else if (originalEntranceCount == 2) {
                return;
            } else if (originalEntranceCount == 4) {
                return;
            }
        } else if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING)) {
            if (originalEntranceCount == 2) {
                return;
            }
        }
        throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
    }
    // done takahara step4でやったように、メソッドの定義順序、呼び出し順序に合わせてみましょう by jflute (2026/10/23)
    // done jflute ↑対応しました！メソッドの定義順序をbuyPassportでの呼び出し順序に合わせました！

    // test_class_letsFix_refactor_recycleで追加したメソッド
    // #1on1: $今見たら、priceの部分だけが違うだけで、もうちょい抽象化できるかも (2026/10/09)
    // done takahara ↑の通り、もうちょい再利用のスコープを広めてみましょう by jflute (2026/10/09)
    // done takahara checkQuantity()にpublicになってる。公開する必要がないのでprivateでいいかなと by jflute (2026/10/09)
    // #1on1: checkQuantity() という名前、「在庫をチェックする」 (2026/10/09)
    // $若干、抽象的過ぎる？
    // 過ぎるかどうかは置いておいて、事実抽象的ではある。
    // 「在庫をチェックする」という言葉なら、在庫の枯渇チェックもあれば、在庫の品質チェックもあるかも。
    // 逆に言うと、色々と入れることができる(汎用性)。
    // 一方で、メソッド名だけでは何をやってるかわからない(直感性)。
    // SoldOutだけとは限定していないメソッドになっている。
    // 汎用性を重視したい場面なのか、直感性を重視したい場面なのか。
    // そこに意図があるかどうか。
    //
    // 後で在庫チェックの種類が増えた時、修正が少なく済むのは汎用性。
    // 一方で、そこまで気にせず、もっと呼び出し側の直感性を重視するか？
    // これ以上、Passportの種類がもっと増えるのかどうか？次第でもある。
    //
    // $今回の場合は、一つだから、直感性の方がいいかも？
    // 確かに、在庫のチェック、これ以上増える可能性があるかと言ったらかなり少ない。
    // なので、その考え方もとても良いと思う。
    //
    // done takahara ということで、↑を踏まえてメソッド名を変えてみましょう by jflute (2026/10/09)
    // done jflute 関数名をcheckQuantityから修正しました！
    // done takahara isだと、ほぼほぼ戻り値booleanイメージになってしまう by jflute (2026/10/23)
    // なので、throwしてる感のあるメソッド名を付けた方が良いかなと。
    // $assertとか
    // e.g. assertQuantityEnough(), throwIfSoldOut()
    // Good, assertの方が前提条件を書く感じになるので一般的かなと。
    // assertの後ろは期待する状態(正しい状態)が来る。
    // checkQuantityEnough(), checkSoldOut() だと、どっちだと例外？
    // (checkQuantity()は目的語も抽象的だし動詞も抽象的だった)
    //
    // 会話上の抽象度のお話。抽象度が変わると会話が変になったり違う意味をもったりする。
    // プログラムでも同じ話なので、抽象度のコントロールというのが大事。
    /**
     * チケットの数量が十分かどうかを確かめるメソッド。
     */
    private void assertQuantityEnough(int originalEntranceCount, String ticketTime) {
        int quantity;
        if (ticketTime.equals(TICKET_TIME_ALL_DAY_STRING)) {
            if (originalEntranceCount == 1) {
                quantity = oneDayQuantity;
            } else if (originalEntranceCount == 2) {
                quantity = twoDayQuantity;
            } else if (originalEntranceCount == 4) {
                quantity = fourDayQuantity;
            } else {
                throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
            }
        } else if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING)) {
            if (originalEntranceCount == 2) {
                quantity = nightOnlyTwoDayQuantity;
            } else {
                throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
            }
        } else {
            throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
        }
        if (quantity <= 0) {
            throw new TicketSoldOutException("Sold out");
        }
    }

    // #1on1: 銀座のjazzbarのお話。jazzfluteのお話。jfluteのお話 (2026/10/23)
    // done jflute handedMoneyが買いたいチケットに対して十分かどうかを判別する関数を追加しました！
    // done こっちも is で throw するのではなく、assertにしましょう by jflute (2026/11/06)
    /**
     * 渡されたお金が、入場回数・チケットタイプに照らして十分あるかを確認するメソッド
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @param originalEntranceCount 何日利用できるチケットか
     * @param ticketTime 一日中使用できる場合はallDay、夜のみ使用できる場合はnightOnly
     */
    private void assertHandedMoneyEnough(int handedMoney, int originalEntranceCount, String ticketTime) {
        if (ticketTime.equals(TICKET_TIME_ALL_DAY_STRING)) {
            if (originalEntranceCount == 1 && handedMoney < ONE_DAY_PRICE) {
                throw new TicketShortMoneyException("Short Money");
            } else if (originalEntranceCount == 2 && handedMoney < TWO_DAY_PRICE) {
                throw new TicketShortMoneyException("Short Money");
            } else if (originalEntranceCount == 4 && handedMoney < FOUR_DAY_PRICE) {
                // done takahara ↑3になっちゃってる。4です。 by jflute (2026/10/23)
                throw new TicketShortMoneyException("Short Money");
            }
        } else if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING)) {
            if (originalEntranceCount == 2 && handedMoney < NIGHT_ONLY_TWO_DAY_PRICE) {
                throw new TicketShortMoneyException("Short Money");
            }
        }
    }

    // done jflute "入場回数"と"一日/夜のみ"の情報からpriceを導出するメソッドを定義しました
    /**
     * "入場回数"と"一日/夜のみ"の情報からpriceを導出するメソッド
     * @param originalEntranceCount 入場回数
     * @param ticketTime "一日/夜のみ"の情報
     * @return チケットの値段
     */
    private int calculatePrice(int originalEntranceCount, String ticketTime) {
        // done takahara 3を入れた場合、どうなる？汎用buyメソッドで3を指定できちゃうので by jflute (2026/10/23)
        // done jflute ↑最初にassertTicketTypeAndOriginalEntranceCountCorrectを実行するようにしました
        // 基本的には例外で落とすとかの方が良い。スルーは誤動作になっちゃう。
        // 3だとpriceに前の人の金額が入ってて、売上計上までされてしまう。
        // かつ、在庫が減ってしまう。(実際は買えてないのに)
        // done takahara priceに前の人の情報が残ってるのが怖い by jflute (2026/10/23)
        // done jflute 最初に前の人の購入履歴を初期化するメソッドを実行するようにしました
        // 頑張れば間違った売上計上は防ぐことはできるが、万が一でも違う人の情報を使いたくない。
        // (問題なかったとしても、残すはやめておきたい)
        // done takahara buy利用者も内部利用も "allDay" とハードコードしているので... by jflute (2026/10/23)
        // done jflute buyTicketの「呼び出し」側の不備はassertTicketTypeAndOriginalEntranceCountCorrectで防げるようにしたのですが、
        //  「内部利用者」である本メソッドを作成する際に起きるタイポを防ぐにはどうすればいいか案が思い浮かばなかったです。
        // スペルミスとかで簡単に破綻してしまう。コードの表現変更もしたくなったときにやりづらい。
        // (内部利用だけだったらまだしも、たくさんいる想定のbuy利用者もハードコードになるので)
        // #1on1: スペルミスしたとき、実行時に変な動きにならないようにはできた。 (2026/11/06)
        // コンパイル時点でスペルミスを防ぐためにはどうしたらいいだろう？という話。
        // エラーが出るタイミング二種類: コンパイルエラー(チェック)、実行時エラー(チェック)
        // 今のassertは実行時エラー。でもコンパイルエラーにできた方がベター。
        // hint1: すでに ONE_DAY_PRICE, TWO_DAY_PRICE の指定はタイプセーフになっている。
        // done takahara ↑同じ要領で、"allDay" や "nightOnly" もスペルミスをコンパイルエラーに by jflute (2026/11/06)
        int price;
        if (ticketTime.equals(TICKET_TIME_ALL_DAY_STRING)) {
            if (originalEntranceCount == 1) {
                price = ONE_DAY_PRICE;
            } else if (originalEntranceCount == 2) {
                price = TWO_DAY_PRICE;
            } else if (originalEntranceCount == 4) {
                price = FOUR_DAY_PRICE;
            } else {
                throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
            }
        } else if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING)) {
            if (originalEntranceCount == 2) {
                price = NIGHT_ONLY_TWO_DAY_PRICE;
            } else {
                throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
            }
        } else {
            throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
        }
        return price;
    }

    /**
     * 特定のチケットの数を1つ減らすメソッド
     * @param originalEntranceCount 入場回数
     * @param ticketTime "一日/夜のみ"の情報
     */
    private void subtractQuantity(int originalEntranceCount, String ticketTime) {
        if (ticketTime.equals(TICKET_TIME_ALL_DAY_STRING)) {
            if (originalEntranceCount == 1) {
                oneDayQuantity--;
            } else if (originalEntranceCount == 2) {
                twoDayQuantity--;
            } else if (originalEntranceCount == 4) {
                fourDayQuantity--;
            } else {
                throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
            }
        } else if (ticketTime.equals(TICKET_TIME_NIGHT_ONLY_STRING)) {
            if (originalEntranceCount == 2) {
                nightOnlyTwoDayQuantity--;
            } else {
                throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
            }
        } else {
            throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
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
    // done takahara javadoc, 戻り値の説明がない by jflute (2026/11/27)
    /**
     * 特定のチケットの数を返すメソッド
     * @param originalEntranceCount 入場回数
     * @param ticketTime "一日/夜のみ"の情報
     * @return チケットの数
     */
    public int getQuantity(int originalEntranceCount, String ticketTime) {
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

        throw new TicketTimeAndOriginalEntranceCountIncorrectException("TicketTimeとOriginalEntranceCountの組み合わせがおかしいです");
    }

    /**
     * @return 利益の総数
     */
    public Integer getSalesProceeds() {
        return salesProceeds;
    }
}
