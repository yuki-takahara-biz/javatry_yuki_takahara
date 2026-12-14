package org.docksidestage.bizfw.basic.buyticket;

/**
 * @author takahara
 */
public class TicketBuyResult {

    private final Ticket ticket;
    private final int change;

    public TicketBuyResult(int change, Ticket ticket) {
        this.change = change;
        this.ticket = ticket;
    }

    /**
     * @return 買ったチケット
     */
    public Ticket getTicket() {
        return ticket;
    };

    /**
     * @return お釣り
     */
    public int getChange() {
        return change;
    };
}
