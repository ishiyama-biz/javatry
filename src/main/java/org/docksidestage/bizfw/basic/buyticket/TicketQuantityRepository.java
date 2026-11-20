package org.docksidestage.bizfw.basic.buyticket;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author kazuki.ishiyama
 */
public class TicketQuantityRepository {
    private final Map<String, Integer> ticketQuantities;

    public void decrease(String ticketName) {
        // TODO ishiyama でたらめなnameを入れられたときにわかりやすい例外を投げておいたほうが良い by jflute (2026/11/20)
        // 一応、コンストラクターでチケット種別分用意しているので間違えなければありえないけど...
        // クラスが分かれているし汎用的に使われる可能性もあるので、そういったところ気を使っていきたい
        // 引数チェック、どこまでしっかりやるか話。DBFluteの引数assertの例。
        ticketQuantities.put(ticketName, ticketQuantities.get(ticketName) - 1);
    }

    public Integer getTicketQuantityOf(String ticketName) {
        return ticketQuantities.get(ticketName);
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
