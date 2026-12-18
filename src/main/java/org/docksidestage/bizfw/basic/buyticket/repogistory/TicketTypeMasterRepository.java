package org.docksidestage.bizfw.basic.buyticket.repogistory;

import java.util.*;
import java.util.function.BiConsumer;

import org.docksidestage.bizfw.basic.buyticket.TicketKeys;

// #1on1: 伝統的なシングルトンパターン！ (2026/11/20)
// javatryではフレームワークないので、これしかない！
/**
 * @author kazuki.ishiyama
 */
public class TicketTypeMasterRepository {
    // done ishiyama 定義位置整理、せめてコンストラクターはオーソドックスな場所に by jflute (2026/11/20)
    private final Map<TicketKeys, TicketType> ticketTypes;

    private static final TicketTypeMasterRepository INSTANCE = new TicketTypeMasterRepository();
    private TicketTypeMasterRepository() {
        ticketTypes = new LinkedHashMap<>();
        ticketTypes.put(TicketKeys.OneDayPassport, new TicketType( 10,7400, false, 1));
        ticketTypes.put(TicketKeys.TwoDayPassport,  new TicketType(10,13200, false, 2));
        ticketTypes.put(TicketKeys.FourDayPassport,  new TicketType(10,22400, false, 4));
        ticketTypes.put(TicketKeys.NightOnlyTwoDayPassport,  new TicketType(10,13200, true, 2));
    }
    public static TicketTypeMasterRepository getInstance() {
        return INSTANCE;
    }

    public TicketType getTicketTypeOf(TicketKeys ticketKeys) {
        return ticketTypes.get(ticketKeys);
    }

    public void ticketTypeForEach(BiConsumer<TicketKeys, TicketType> action) { ticketTypes.forEach(action);}

    // #1on1: Mapを公開していないので今の実装でOK。もし公開する時の話で... (2026/11/20)
    // return Collections.unmodifiableMap(variableMap);
    // の紹介。

    // #1on1: 独立ファイルにするかどうか？ (2026/12/04)
    // (Javaの場合、インナークラスは外部クラスに属したクラスに必ずなる)
    // (ファイルが独立してないと、独立クラスにならない)
    // 物理と論理の直結性or独立性、どっちがよい？話。
    //
    // _/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/
    // 理想の1位でしくじって最下位のお話。安定した2位のお話。
    // _/_/_/_/_/_/_/_/
    // ↑言語のお話も。
    //
    // まあ業務の現場の一般的な話で言うと、インナークラスは特別なとき以外は使わない傾向。
    // o やっぱりファイル構成から見えないクラスになる (Javaのコンセプトのメリットを得られにくい)
    // o 単純にインナークラスの文法を知らない人が多い!?
    // 本当にしょぼいその場限りのクラスだけインナークラスって感覚かも。
    //
    // jfluteは、フレームワークの中ではある程度狙って使うことはまあまあある。
    //
    // done ishiyama インナークラスでもいいので、JavaDocをお願い by jflute (2026/12/04)

    /**
     * チケットの種類を保持するオブジェクトのモデル
     */
    public static class TicketType {
        private final int maxQuantity;
        private final int price;
        private final boolean isNightOnly;
        private final int initialUses;

        TicketType(int quantity, int price, boolean isNightOnly, int initialUses) {
            this.maxQuantity = quantity;
            this.price = price;
            this.isNightOnly = isNightOnly;
            this.initialUses = initialUses;
        }

        public int getMaxQuantity() {
            return maxQuantity;
        }

        public int getPrice() {
            return price;
        }

        public boolean isNightOnly() {
            return isNightOnly;
        }

        public int getInitialUses() {
            return initialUses;
        }
    }
}
