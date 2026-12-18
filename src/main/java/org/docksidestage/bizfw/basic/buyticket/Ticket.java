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

import java.time.LocalDateTime;

import org.docksidestage.bizfw.basic.buyticket.repogistory.TicketTypeMasterRepository;

/**
 * @author jflute
 * @author kazuki.ishiyama
 */
public class Ticket {

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    // #1on1: タグコメントについて。なぜ右？なぜ3行？のお話 (2026/10/14)
    // #1on1: タグコメントから、インスタンス変数のカテゴリ化について (2026/10/14)
    // 空行空けるだけでも違う。一番手軽なカテゴリ化。
    // #1on1: チケットの識別子の扱いを、Stringではなく、何かしらの間違いの識別子に (2026/11/20)
    // $DBで持つことを想定したときに、そのへんどう扱うのが良いのかわからなかった。
    // 仮にDBでticketNameをvarcharでもったとしても、プログラム上の引き渡し識別子の型はStringでなくても良い。
    // そのStringのticketNameの代わりになるような識別子の型があると良いかな？
    private final TicketKeys ticketKey;
    private int remainingUses;

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    /**
     * チケットの種類を指定してインスタンスを作成
     * @param ticketKey このインスタンスが対応するチケットの種類
     */
    public Ticket(TicketKeys ticketKey) {
        // this.displayPrice = displayPrice;
        // done ishiyama あんまり現場でやらない書き方なので、やらない方が無難かも!? by jflute (2026/10/26)
        // 文法的には正しいけど、残念ながらほぼ見かけないというところがあって...
        // レアなのかレアじゃないのかは人によるが...
        // (会社のプログラミングとOSSの自分のプログラミングの違いも)
        // this.remainingUses = initialUses;
        // this.initialUses = initialUses;
        // done ishiyama 英語の文法的な正しさは置いておいて、nightOnly/onlyNightの業務用語は統一した方が良い by jflute (2026/10/26)
        // (英語の表現的に自然だからってことで変えるのはOKだけど、特になければ合わせた方が良い)
        // this.isOnlyNight = isNightOnly;
        this.ticketKey = ticketKey;
        this.remainingUses = getTicketType().getInitialUses();
    }

    // ===================================================================================
    //                                                                             In Park
    //                                                                             =======
    // done ishiyama throwする例外の抽象度がバラバラ by jflute (2026/12/04)
    // 個別の例外を作るかどうか？
    // o 個別catchする可能性があるかどうか？
    // o catch可能性がないにしても、重要な例外だから主張しておきたいか？
    //   (例外クラス名がタイトルになる)
    // DBFluteの例外のお話。
    // $RuntimeExceptionがthrowされてきたら、このフレームワーク大丈夫かな？って思ったり
    // Good。
    // 一般的なところ!?jflute的なところで、せめてものRuntimeExceptionは投げず、
    // まあボカすにしても IllegalStateException がマシかなと。
    // jfluteだと、ボカすときでも、
    // IllegalArgumentException と IllegalStateException を使い分けている。
    /**
     * パークへの入場処理
     * @throws IllegalStateException チケットの残使用回数が足りない場合
     * @throws IllegalStateException  チケットが対応する時間ではない場合
     */
    public void doInPark() {
        if (isUnavailable()) {
            throw new IllegalStateException("This ticket has no remaining uses : displayedPrice=" + getDisplayPrice());
        }
        assertNightOnly();
        remainingUses--;
    }

    // done ishiyama もうAccessor感じゃなくロジック感あるので、定義位置もAccessorの外へ by jflute (2026/10/26)
    // #1on1: $alreadyIn → invalid → (nightOnlyで変) → available (逆になった) (2026/10/26)
    // 実装は合ってたので、名前が逆転しちゃっていただけ。
    // done ishiyama 意味を正しましょう by jflute (2026/10/26)
    /**
     * チケットの残使用回数が残っているかを確認
     * @return チケットの残使用回数が残っている場合は True, そうでない場合は False
     */
    public boolean isUnavailable() {
        return remainingUses <= 0;
    }

    private void assertNightOnly() {
        if (!isNightOnly()) {
            return;
        }
        LocalDateTime nowDate = LocalDateTime.now();
        if (nowDate.getHour() < 17) {
            throw new IllegalStateException("The night-only ticket is used before 17:00");
        }
    }

    // ===================================================================================
    //                                                                        Ticket Types
    //                                                                        ============
    // #1on1: 判定facadeメソッドGood (2026/11/20)
    // 厳密には、なくても実現できなくないものだけど、TwoDayの判定がよく使われるということで、
    // 簡易に判定できるようにするために用意するのはアリ。
    // $一箇所だけでもメソッド化するつもりだった、判定のロジックはTicketにあった方が管理しやすい。
    // $リファクタリングなどあったときでも追従できる。
    // 現時点の実装だとそのとおりで、TwoDayPassport.name ってやるお作法を隠蔽するという意味でGood。
    // done jflute ここ後で (2026/11/20)
    // #1on1: 戻ってきた。今の実装(String識別子)だったら隠蔽したい。 (2026/11/20)
    // 一方で、enum識別子で扱っているなら、無理に隠蔽することはない。
    // (isメソッドの存在意義が薄くなる)
    /**
     * チケットが TowDayPassport かどうか
     * @return チケットが TowDayPassport であれば True, そうでなければ Fasle
     */
    public boolean isTwoDayPassport() {
        return ticketKey.equals(TicketKeys.TwoDayPassport);
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    // done ishiyama getterのjavadocジレンマ、概要なくてもOKです by jflute (2026/12/04)
    // jfluteだったら、概要が不要なので、@returnのみのjavadocにしちゃう。
    // 戻り値の対象さえ説明すれば十分なメソッドということで。(getter/setterだけ特殊)
    // javadocの概要は常に埋めないといけないわけじゃない。
    // jflute的には、@param, @returnの方が優先度が高い。
    /**
     * @return チケットの購入金額
     */
    public int getDisplayPrice() {
        return getTicketType().getPrice();
    }

    /**
     * @return チケットを購入時の使用可能回数
     */
    public int getInitialUses() {
        return getTicketType().getInitialUses();
    }

    /**
     * @return チケットが夜間のみ対応であれば True, そうでなければ False
     */
    public boolean isNightOnly() {
        return getTicketType().isNightOnly();
    }

    /**
     * @return チケットの種類
     */
    private TicketTypeMasterRepository.TicketType getTicketType() {
        return TicketTypeMasterRepository.getInstance().getTicketTypeOf(ticketKey);
    }
}
