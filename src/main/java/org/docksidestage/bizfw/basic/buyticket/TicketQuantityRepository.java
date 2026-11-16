package org.docksidestage.bizfw.basic.buyticket;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author kazuki.ishiyama
 */
public class TicketQuantityRepository {
    private final Map<String, Integer> ticketQuantities;

    public void decrease(String ticketName) {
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
