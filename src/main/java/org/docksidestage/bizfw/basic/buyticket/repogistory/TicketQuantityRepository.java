package org.docksidestage.bizfw.basic.buyticket.repogistory;

import java.util.LinkedHashMap;
import java.util.Map;

import org.docksidestage.bizfw.basic.buyticket.TicketKeys;

// done ishiyama そろそろpackage分けした方がいいかも by jflute (2026/12/04)
// buyticket
//  |-repository
//  |
//  |-(その他)
/**
 * @author kazuki.ishiyama
 */
public class TicketQuantityRepository {
    private final Map<TicketKeys, Integer> ticketQuantities;

    public void decrease(TicketKeys ticketKey) {
        // done ishiyama でたらめなnameを入れられたときにわかりやすい例外を投げておいたほうが良い by jflute (2026/11/20)
        // 一応、コンストラクターでチケット種別分用意しているので間違えなければありえないけど...
        // クラスが分かれているし汎用的に使われる可能性もあるので、そういったところ気を使っていきたい
        // 引数チェック、どこまでしっかりやるか話。DBFluteの引数assertの例。
        // ishiyama enum により出鱈目な値を入れらないようになりました。
        ticketQuantities.put(ticketKey, ticketQuantities.get(ticketKey) - 1);
    }

    public Integer getTicketQuantityOf(TicketKeys ticketKey) {
        return ticketQuantities.get(ticketKey);
    }

    private static final TicketQuantityRepository INSTANCE = new TicketQuantityRepository();
    private TicketQuantityRepository() {
        ticketQuantities = new LinkedHashMap<>();
        TicketTypeMasterRepository.getInstance().ticketTypeForEach((name, type) -> {ticketQuantities.put(name, type.getMaxQuantity());});
    }
    public static TicketQuantityRepository getInstance() {
        return INSTANCE;
    }
}
