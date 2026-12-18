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

import org.docksidestage.bizfw.basic.buyticket.Ticket;
import org.docksidestage.bizfw.basic.buyticket.TicketBooth;
import org.docksidestage.bizfw.basic.buyticket.TicketBooth.TicketShortMoneyException;
import org.docksidestage.bizfw.basic.buyticket.TicketBuyResult;
import org.docksidestage.unit.PlainTestCase;

/**
 * The test of class. <br>
 * Operate exercise as javadoc. If it's question style, write your answer before test execution. <br>
 * (javadocの通りにエクササイズを実施。質問形式の場合はテストを実行する前に考えて答えを書いてみましょう) <br>
 * 
 * If ambiguous requirement exists, you can determine specification that seems appropriate. <br>
 * (要件が曖昧なところがあれば、適切だと思われる仕様を決めても良いです)
 * 
 * @author jflute
 * @author kazuki ishiyama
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
        TicketBooth booth = TicketBooth.getInstance();
        booth.buyOneDayPassport(7400);
        int sea = booth.getOneDayPassportQuantity();
        log(sea); // your answer? => 9 (o)
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_overpay() {
        TicketBooth booth = TicketBooth.getInstance();
        booth.buyOneDayPassport(10000);
        Integer sea = booth.getSalesProceeds();
        log(sea); // your answer? => 10000 (o) -> 7400 (test_class_letsFix_salesProceedsIncrease)
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_nosales() {
        TicketBooth booth = TicketBooth.getInstance();
        Integer sea = booth.getSalesProceeds();
        log(sea); // your answer? => null (o)
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_wrongQuantity() {
        Integer sea = doTest_class_ticket_wrongQuantity();
        log(sea); // your answer? => 7399(x) -> 9 -> 10 (test_class_letsFix_ticketQuantityReduction)
        // getSalesProceeds() が呼ばれているかと思ったけど getQuantity() の方だった
    }

    private Integer doTest_class_ticket_wrongQuantity() {
        TicketBooth booth = TicketBooth.getInstance();
        int handedMoney = 7399;
        try {
            booth.buyOneDayPassport(handedMoney);
            fail("always exception but none");
        } catch (TicketShortMoneyException continued) {
            log("Failed to buy one-day passport: money=" + handedMoney, continued);
        }
        return booth.getOneDayPassportQuantity();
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
        // done
    }

    /**
     * Fix the problem of sales proceeds increased by handed money. (Don't forget to fix also previous exercise answers) <br>
     * (受け取ったお金の分だけ売上が増えていく問題をクラスを修正して解決しましょう (以前のエクササイズのanswerの修正を忘れずに))
     */
    public void test_class_letsFix_salesProceedsIncrease() {
        TicketBooth booth = TicketBooth.getInstance();
        booth.buyOneDayPassport(10000);
        Integer sea = booth.getSalesProceeds();
        log(sea); // should be same as one-day price, visual check here
        // done
    }

    // #1on1: バグの種類 (2026/10/02)
    // A. 複数行でバグ: 一行一行を独立して見てても見つからない (流れをみないと見つけられない)
    // B. 単行でバグ: 一行でダメってことがわかる、ので見つけやすい
    //
    // "A" はケースによってはなかなかやっかいなので要注意。
    // しかも今回の "A" は、普段は正常に動いて、例外の時だけ不具合になる。

    /**
     * Make method for buying two-day passport (price is 13200). (which can return change as method return value)
     * (TwoDayPassport (金額は13200) も買うメソッドを作りましょう (戻り値でお釣りをちゃんと返すように))
     */
    public void test_class_letsFix_makeMethod_twoday() {
        // uncomment after making the method
        TicketBooth booth = TicketBooth.getInstance();
        int money = 14000;
        int change = booth.buyTwoDayPassport(money).getChange();
        Integer sea = booth.getSalesProceeds() + change;
        log(sea); // should be same as money

        // and show two-day passport quantity here
        log(booth.getTwoDayPassportQuantity());

        // done

        // 最初 two-day passport は one-day passport 2 枚渡す運用かと思ったけど、
        // tow-day passport の枚数を出力することを求められているから多分別物であると判断
    }

    /**
     * Recycle duplicate logics between one-day and two-day by e.g. private method in class. (And confirm result of both before and after) <br>
     * (OneDayとTwoDayで冗長なロジックがあったら、クラス内のprivateメソッドなどで再利用しましょう (修正前と修正後の実行結果を確認))
     */
    public void test_class_letsFix_refactor_recycle() {
        TicketBooth booth = TicketBooth.getInstance();
        booth.buyOneDayPassport(10000);
        log(booth.getOneDayPassportQuantity(), booth.getSalesProceeds()); // should be same as before-fix
        // before : 9,7400
        // after : 9,7400
        // ishiyama : updated
        // `rethrow` を書かないといけない記憶がぼんやりとがあったけど、 RuntimeException や Error は書かなくてよかった (Claude と相談)
        // #1on1: step7のチェック例外のところでじっくり (2026/10/14)
    }

    // ===================================================================================
    //                                                                           Challenge
    //                                                                           =========
    /**
     * Now you cannot get ticket if you buy one-day passport, so return Ticket class and do in-park. <br>
     * (OneDayPassportを買ってもチケットをもらえませんでした。戻り値でTicketクラスを戻すようにしてインしましょう)
     */
    public void test_class_moreFix_return_ticket() {
        // uncomment out after modifying the method
        TicketBooth booth = TicketBooth.getInstance();
        Ticket oneDayPassport = booth.buyOneDayPassport(10000).getTicket();
        log(oneDayPassport.getDisplayPrice()); // should be same as one-day price
        log(oneDayPassport.isUnavailable()); // should be false
        oneDayPassport.doInPark();
        log(oneDayPassport.isUnavailable()); // should be true
    }

    /**
     * Now also you cannot get ticket if two-day passport, so return class that has ticket and change. <br>
     * (TwoDayPassportもチケットをもらえませんでした。チケットとお釣りを戻すクラスを作って戻すようにしましょう)
     */
    public void test_class_moreFix_return_whole() {
        // uncomment after modifying the method
        TicketBooth booth = TicketBooth.getInstance();
        int handedMoney = 20000;
        TicketBuyResult buyResult = booth.buyTwoDayPassport(handedMoney);
        Ticket twoDayPassport = buyResult.getTicket();
        int change = buyResult.getChange();
        log(twoDayPassport.getDisplayPrice() + change); // should be same as money
    }

    // done jflute 次回ここから (2026/10/14)
    /**
     * Now you can use only one in spite of two-day passport, so fix Ticket to be able to handle plural days. <br>
     * (TwoDayPassportなのに一回しか利用できません。複数日数に対応できるようにTicketを修正しましょう)
     */
    public void test_class_moreFix_usePluralDays() {
        TicketBooth booth = TicketBooth.getInstance();
        int handedMoney = 20000;
        TicketBuyResult buyResult = booth.buyTwoDayPassport(handedMoney);
        Ticket twoDayPassport = buyResult.getTicket();
        log(twoDayPassport.isUnavailable());
        twoDayPassport.doInPark();
        log(twoDayPassport.isUnavailable());
        twoDayPassport.doInPark();
        log(twoDayPassport.isUnavailable());
    }

    /**
     * Accurately determine whether type of bought ticket is two-day passport or not by if-statement. (fix Ticket classes if needed) <br>
     * (買ったチケットの種別がTwoDayPassportなのかどうかをif文で正確に判定してみましょう。(必要ならTicketクラスたちを修正))
     */
    public void test_class_moreFix_whetherTicketType() {
        // uncomment when you implement this exercise
        TicketBooth booth = TicketBooth.getInstance();
        Ticket oneDayPassport = booth.buyOneDayPassport(10000).getTicket();
        showTicketIfNeeds(oneDayPassport);
        TicketBuyResult buyResult = booth.buyTwoDayPassport(14000);
        Ticket twoDayPassport = buyResult.getTicket();
        showTicketIfNeeds(twoDayPassport);
    }

    // uncomment when you implement this exercise
    private void showTicketIfNeeds(Ticket ticket) {
        // #1on1: nightOnlyは意図的に含むにしたか？ (2026/10/26)
        // $nightOnlyは考えれてなかった、ただ意図がわからなかったのでシンプルな実装にした
        // nightOnlyが出てきた時に「あれ？さっきのシンプルなロジック大丈夫か？」って思えるかどうか？
        // 「あっそういうことか」の思い出を一度持っておくことが大事。
        // 手練になると、nightOnlyTwoDayが出てきた瞬間に危ないって思う。
        // done ishiyama せっかくなので、nightOnlyは含めない判定にしましょう by jflute (2026/10/26)
        // 今後あらゆる種類のチケットが出てきても「(純粋な)TwoDayPassport」だけがtrueになるように。
        if (ticket.isTwoDayPassport()) { // write determination for two-day passport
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
        // your confirmation code here
        TicketBooth booth = TicketBooth.getInstance();
        Ticket fourDayPassport = booth.buyFourDayPassport(30000).getTicket();
        log(fourDayPassport.getInitialUses());
    }

    /**
     * Fix it to be able to buy night-only two-day passport (price is 7400), which can be used at only night. <br>
     * (NightOnlyTwoDayPassport (金額は7400) のチケットも買えるようにしましょう。夜しか使えないようにしましょう)
     */
    public void test_class_moreFix_wonder_night() {
        // your confirmation code here
        TicketBooth booth = TicketBooth.getInstance();
        Ticket nightOnlyPassport = booth.buyNightOnlyTwoDayPassport(30000).getTicket();
        // TODO ishiyama 修行++: UnitTestがテスト実行時間に依存しているのをどうにかしたい by jflute (2026/10/26)
        try {
            nightOnlyPassport.doInPark();
            log("入れました。");
        } catch (RuntimeException exception) {
            log("まだ入れません。");
        }
    }

    // ===================================================================================
    //                                                                         Bonus Stage
    //                                                                         ===========
    /**
     * Refactor the code to the best readable code you can think of. <br>
     * (自分の中で思う最高に可読性の高いコードにリファクタリングしてみましょう)
     */
    // リファクタリングは、 public メソッド自体変更しても良いのか？（すでに結構変えてはいるが）
    // クラスを追加しても良いのか
    // チケットの種類はこの先もかなり増える想定か
    // - 増える → チケットの種類を動的に管理
    // - 増えない → チケットの種類をクラスなど静的なコードとして管理
    // TicketBooth の扱いがよくわからない。メソッドごとにインスタンス化しているが、本来は 1 つのインスタンスを共有した方がいいのでは？
    // 基本的にこのクラスの範囲内で TicketBooth が動き、対外的には、払われたお金を int で渡され、チケットのインスタンスと、お釣りを int で返せたらいいということ？
    //
    // 実装方針：
    // Ticket はファクトリー系の実装か、クラスの継承による分割をしたい
    // デザインパターンを見たけど随分忘れている（https://qiita.com/ichi-naka/items/ee09c9341f85c18f748a）
    // #1on1: うむ、OKです。既存のコードでデグレがないように注意。 (2026/10/26)
    public void test_class_moreFix_yourRefactoring() {
        // done
        // #1on1: $他のやり方、他の人のやり方など、知りたい (2026/12/18)
        // o Map使うのは同じ (TicketBoothにmapが多いけど)
        // o TicketTypeがenum話
        // o check, validate, assertの言葉の話 (抽象度の話)
        
        // $Ticketクラスを継承したやり方は？
        // o quantityは結局管理情報
        // o $nightOnlyの処理とか
        // o 継承してTicketに種別に振る舞いを持たせるのはアリ
        // o もっと複雑になってきたらそっちの方が良い (だんだんif文だらけになってきちゃうので)
    }

    /**
     * Write intelligent JavaDoc comments seriously on the public classes/constructors/methods of the Ticket class. <br>
     * (Ticketクラスのpublicなクラス/コンストラクター/メソッドに、気の利いたJavaDocコメントを本気で書いてみましょう) <br>
     * <br>
     * Seriously → With the intention that the Ticket class (for example) becomes open source and is used by hundreds of people. <br>
     * (本気で → Ticketクラスが(例えば)オープンソースになって何百人の人から利用される想定のつもりで。)
     */
    public void test_class_moreFix_yourSuperJavaDoc() {
        // your confirmation code here
    }

    // ===================================================================================
    //                                                                         Devil Stage
    //                                                                         ===========
    /**
     * If your specification is to share inventory (quantity) between OneDay/TwoDay/...,
     * change the specification to separate inventory for each OneDay/TwoDay/.... <br>
     * (もし、OneDay/TwoDay/...で在庫(quantity)を共有する仕様になってたら、
     * OneDay/TwoDay/...ごとに在庫を分ける仕様に変えてみましょう)
     */
    public void test_class_moreFix_zonedQuantity() {
        // your confirmation code here
    }
}
