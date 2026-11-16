package org.docksidestage.bizfw.basic.buyticket;

import java.util.*;
import java.util.function.BiConsumer;

/**
 * @author kazuki.ishiyama
 */
public class TicketTypeMasterRepository {
    private final Map<String, TicketType> ticketTypes;

    public TicketType getTicketTypeOf(String ticketName) {
        return ticketTypes.get(ticketName);
    }

    public void ticketTypeForEach(BiConsumer<String, TicketType> action) { ticketTypes.forEach(action);}

    private static final TicketTypeMasterRepository INSTANCE = new TicketTypeMasterRepository();
    private TicketTypeMasterRepository() {
        ticketTypes = new LinkedHashMap<>();
        ticketTypes.put(TicketKeys.OneDayPassport.name, new TicketType( 10,7400, false, 1));
        ticketTypes.put(TicketKeys.TwoDayPassport.name,  new TicketType(10,13200, false, 2));
        ticketTypes.put(TicketKeys.FourDayPassport.name,  new TicketType(10,22400, false, 4));
        ticketTypes.put(TicketKeys.NightOnlyTwoDayPassport.name,  new TicketType(10,13200, true, 2));
    }
    public static TicketTypeMasterRepository getInstance() {
        return INSTANCE;
    }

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
