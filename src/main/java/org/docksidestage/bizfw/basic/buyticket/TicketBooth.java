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

// done ishiyama せっかくなので自分名前を刻みましょう、authorの追加をお願いします by jflute (2026/10/02)
// #1on1: 現実の世界と仕様を比較すると、TicketBoothの立体感を見えて良い (2026/10/26)

import org.docksidestage.bizfw.basic.buyticket.repogistory.TicketQuantityRepository;
import org.docksidestage.bizfw.basic.buyticket.repogistory.TicketTypeMasterRepository;

/**
 * @author jflute
 * @author kazuki.ishiyama
 */
public class TicketBooth {

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    // #1on1: $quantityという名前から、トータル的な在庫スタイルなのかな？と思ったけど... (2026/10/02)
    // $エクササイズやっていく上で、別物扱いされてるかな？とも思った。
    // 実装コードの方を優先したというのが良いと思いました。
    // quantityだけシンプルな名前になっているのがちょっとした罠。
    // #1on1: 在庫分ける方向にしたとして、quantityをoneDayPassportQuantityにするの迷わなかったか (2026/10/02)
    // $迷わん
    // ここでまたおじゃまします感話。
    // プルリクの差分の行数を減らすプレッシャーを持ってたり...
    //  → $であれば、コミットを分けてあげると工夫はできる
    // quantityのままだとしたら、トータル感が出やすいので、直した方がベターだと思う。
    // コード体裁デザインのバランスの話につながる。
    // twoDayが追加されたことによって、このクラスのバランスは変わったと言える。
    // なので、今のバランスに合わせた体裁にする責任は、いまこの修正をする人にある。
    // $keep it simple で、多少将来が見えてたとしても、今実装はしない方がいいか？
    // 確かに、ケースバイケースにはなります。自信があるか？それだけのスキルがあるか？
    // 無難なのは keep it simple と言える。
    // やるにしても、その意図をしっかりコメントにしておく。
    // コメントあれば、違う方向に進んだとしても、後の人ががっつり直すことを決断しやすい。
    //
    // keep it simple でも、思考は easy であってはいけない。
    // oneDayニュアンスとtotalニュアンスはしっかり見出して切り分けてないといけない。
    //
    // jflute的には、keep it obvious の方がしっくりくるかも。
    // (simpleはeasyと混同されやすい宿命にあるかも!?)
    //
    private Integer salesProceeds; // null allowed: until first purchase

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    private static final TicketBooth INSTANCE = new TicketBooth();

    private TicketBooth() {
    }

    public static TicketBooth getInstance() {
        return INSTANCE;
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
    // done ishiyama @returnを追加で by jflute (2026/10/02)
    /**
     * Buy one-day passport, method for park guest.
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @throws TicketSoldOutException When ticket in booth is sold out.
     * @throws TicketShortMoneyException When the specified money is short for purchase.
     * @return the ticket somebody buys
     */
    public TicketBuyResult buyOneDayPassport(Integer handedMoney) {
        // #1on1: $例外までメソッド化すると流れがわかりにくかもと思った!? (2026/10/02)
        // 確かに例外throw隠蔽しすぎると、どんな前提条件をクリアしてるのかわかりにくくなる。
        // 程度の問題もあるかも。e.g. validatePurchable() とかでまとめることは多い。
        // $validateならわかりやすいかも。
        // 前提条件のチェックなのか？サブの処理なのか？
        // 一方で、流れを重視するなら、
        // assertQuantityExists();
        // assertHandedMoneyEnough();
        // というようにallでまとめるのではなく、個別にチェックを表現するようにするとか。
        // (ただ、1こ1こはメソッド化してしまう)
        // assertと言ったら、ダメだったときは例外が投げられるというイメージ。
        // validatePurchasable(oneDayPassportQuantity, ONE_DAY_PRICE, handedMoney);
        // done ishiyama デクリメントの場所、自分のやり方で統一してOK by jflute (2026/10/14)
        // #1on1: 前置きが流行った話 (2026/10/14)
        // oneDayPassportQuantity--;
        // addSalesProceeds(ONE_DAY_PRICE);
        // return new Ticket(ONE_DAY_PRICE, 1, false);
        return doBuyTicket(handedMoney, TicketKeys.OneDayPassport);
    }

    // done ishiyama @returnを追加で by jflute (2026/10/14)
    // #1on1: IDEのフォーマット定義の話まで踏み込んでみた (2026/10/14)
    // .idea, .settings, .vscode
    /**
     * Buy two-day passport, method for park guest.
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @throws TicketSoldOutException When ticket in booth is sold out.
     * @throws TicketShortMoneyException When the specified money is short for purchase.
     * @return the object that contains information of the ticket you bought and charge.
     */
    public TicketBuyResult buyTwoDayPassport(Integer handedMoney) {
        return doBuyTicket(handedMoney, TicketKeys.TwoDayPassport);
    }

    public TicketBuyResult buyFourDayPassport(Integer handedMoney) {
        // done ishiyama せめて、お釣りの計算というびじねすろじっくは再利用したいところ by jflute (2026/10/26)
        // (小さくてもれっきとしたビジネスロジック、計算が間違ったり、変更されたりとか時のために)
        // #1on1: 一度、最終形のつもりじゃないけどリファクタリングしてみて思考の踊り場を作ると... (2026/10/26)
        // 次の形が見えてきて、本当にやりたかった最終形が見えていくることも。
        // プロトタイピングと言えるかな!? (建築家のプロトタイピングの紹介も)
        // (指の速さのお話も。そういった思考のプロセスを成立させるために、事務的なスピードも必要)
        // done ishiyama 修行++: twoとかfourとかの登場を減らしたい by jflute (2026/10/26)
        return doBuyTicket(handedMoney, TicketKeys.FourDayPassport);
    }

    public TicketBuyResult buyNightOnlyTwoDayPassport(Integer handedMoney) {
        return doBuyTicket(handedMoney, TicketKeys.NightOnlyTwoDayPassport);
    }

    // done ishiyama publicのbuy, privateのbuyを区別する小テクニック by jflute (2026/11/20)
    // 些細なことだけど、一覧で紛れやすい、会話上「buyメソッド」って言った時「どっち？」ってなりやすい。
    // e.g. doBuyTicket(), internalBuyTicket(), ...
    // jfluteとしてはdoBuy形式をよく使う。
    // $内部でpurchaseを使うと表記揺れの心配
    // その心配はあるので、あくまで業務でそういう風に読んでいるのであれば。
    // そういう前提があればの話。
    private TicketBuyResult doBuyTicket(Integer handedMoney, TicketKeys ticketKey) {
        final TicketTypeMasterRepository.TicketType ticketType = TicketTypeMasterRepository.getInstance().getTicketTypeOf(ticketKey);
        if (ticketType == null) {
            throw new IllegalStateException("Ticket type not found: " + ticketKey);
        }
        validatePurchasable(TicketQuantityRepository.getInstance().getTicketQuantityOf(ticketKey), ticketType.getPrice(), handedMoney);
        TicketQuantityRepository.getInstance().decrease(ticketKey);
        addSalesProceeds(ticketType.getPrice());
        return new TicketBuyResult(new Ticket(ticketKey), handedMoney - ticketType.getPrice());
    }

    /**
     * 売り上げを追加
     * @param price 売れたものの価格
     */
    private void addSalesProceeds(Integer price) {
        if (salesProceeds != null) { // second or more purchase
            salesProceeds += price;
        } else { // first purchase
            salesProceeds = price;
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

    // #1on1: check, validate, assert (2026/12/18)
    // 他の人の例: public void isXxxxx() { throw ... }
    // ↑この場合、isって名前だとほぼほぼ戻り値boolean感が世界的にある。
    // throwしてる感を出した方がわかりやすいかなと。
    // throwしてる感の単語:
    // o check: ちょい弱い、booleanも戻しそう、何かに記録しておしまいもあり得る // checkして何をする？
    // o validate: throwされる感が強い方 (ダメだったらthrowされそう)
    // o assert: ほぼほぼthrow
    //
    // メソッド名から何が正しい？何だったらthrowされる？のわかりやすさ:
    // o checkSoldOut(): どっち？
    // o validateSoldOut(): こっちは売り切れを期待しそう (比較的正しいものが来そう、ただ比較的)
    // o assertSoldOut(): 絶対に売り切れを期待している (ほぼ100%正しいものが来るブランド高い)
    //   (assertQuantityExists())
    // 
    // validateQuantityExists → validateQuantity() 目的語に物が来る印象
    // もうちょい広く色々なチェックをするよ感がある。
    // (正解はないけどイメージとして)
    //
    // 言葉の抽象度をコントロールすることで、メソッドのニュアンスを表現できる。
    // 日常でもぼくらは抽象度をコントロールして会話している。
    // プログラミングでも同じ、抽象度が適切でないと変な伝わり方しちゃう。
    // 一方で、抽象度をコントロールすることで表現力の幅が広がる。
    // コードを書く人と読む人で、間接的に会話しているようなもの。会話の(一部)能力が求められる。
    
    // done ishiyama 例外宣言の近くに行きたいところ、canBeBought()と入れ替えれば自然とそうなる by jflute (2026/10/14)
    // #1on1: Javaの場合、上から下のものを呼ぶ慣習が強い (2026/10/14)
    // もともとデフォルトのフォーマットとして、publicが上、privateが下というのがある。
    // そこから自然と、上から下のものを呼ぶな感覚になったかも。
    // でも、JSとか文法的にそもそも上で宣言してからみたいなものもあるので、ケースバイケース。
    /**
     * 購入可能かを調べる。問題がある場合は対応する例外を投げる。
     * @param ticketQuantity チケットの残枚数
     * @param ticketPrice チケットの料金
     * @param handedMoney 支払い金額
     * @throws TicketSoldOutException チケットの残枚数が足りない場合
     * @throws TicketShortMoneyException 支払い金額が足りない場合
     */
    private void validatePurchasable(Integer ticketQuantity, Integer ticketPrice, Integer handedMoney) {
        if (ticketQuantity <= 0) {
            throw new TicketSoldOutException("Sold out");
        }
        if (!canBeBought(handedMoney, ticketPrice)) {
            throw new TicketShortMoneyException("Short money: " + handedMoney);
        }
    }

    // done ishiyama canBeBought() でもいいかな by jflute (2026/10/02)
    // 戻り値がbooleanな時点で、checkIfのニュアンスがすでに入っている。
    // さらに、booleanのメソッド名、助動詞よく使われる。(世界的な慣習として)
    // done ishiyama @throws消し忘れ ($最初validateイメージだった) by jflute (2026/10/02)
    // done ishiyama @returnをぜひ by jflute (2026/10/14)
    /**
     * Check if the user can buy the ticket whose price is `price`.
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @param price the price of ticket. (NotNull, NotMinus)
     * @return true if handedMoney is enough to buy the ticket at its price.
     */
    private boolean canBeBought(Integer handedMoney, Integer price) {
        return handedMoney >= price;
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    // #1on1: 直したのGood (2026/10/02)
    // getQuantity()の呼び出し側が、OneDayニュアンスなのか？Totalニュアンスなのか？
    // そこは気にしないといけないところ。
    // IntelliJを使おうがなんにせよ、呼び出し側一箇所一箇所を見て辻褄が合うか確認は必要。
    public int getOneDayPassportQuantity() {
        return TicketQuantityRepository.getInstance().getTicketQuantityOf(TicketKeys.OneDayPassport);
    }

    public int getTwoDayPassportQuantity() {
        return TicketQuantityRepository.getInstance().getTicketQuantityOf(TicketKeys.TwoDayPassport);
    }

    public Integer getSalesProceeds() {
        return salesProceeds;
    }
}
