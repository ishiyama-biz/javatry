package org.docksidestage.bizfw.basic.buyticket;

// TODO ishiyama インデントがへん by jflute (2026/12/04)
// TODO ishiyama というか誰も使ってなかった by jflute (2026/12/04)
// $単なる消し忘れ
/**
 * @author kazuki.ishiyama
 */
    public class TicketType {
        public final int quantity;
        public final int price;
        public final boolean isNightOnly;
        public final int initialUses;
        TicketType(int quantity, int price, boolean isNightOnly, int initialUses) {
            this.quantity = quantity;
            this.price = price;
            this.isNightOnly = isNightOnly;
            this.initialUses = initialUses;
        }
    }
