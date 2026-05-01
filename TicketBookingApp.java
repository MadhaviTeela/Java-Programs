class TicketBook
{
         private int availableseats = 10;
         public synchronized void bookTicket(String user,int requestedseats)
         {
                    if(requestedseats <= availableseats)
                    {
                              System.out.println(user+" successfully booked "+requestedseats+" tickets");
                              availableseats -= requestedseats;
                              System.out.println("Available seats: "+getAvailableseats());
                    }
                    else
                    {
                              System.out.println("Not enough seats");
                              System.out.println("Available seats: "+getAvailableseats());
                    }
         }
         public int getAvailableseats()
         {
                    return availableseats;
         }
}
class BookingThread extends Thread
{
            private TicketBook bt;
            private String user;
            private int requestedseats;
            BookingThread(TicketBook bt,String user,int requestedseats)
            {
                        this.bt = bt;
                        this.user = user;
                        this.requestedseats = requestedseats;
            }

            public void run()
            {
                   bt.bookTicket(user,requestedseats);
            }
}
class TicketBookingApp
{
         public static void main(String args[])
         {      
               TicketBook bt = new TicketBook();
               BookingThread Thread1 = new BookingThread(bt,"abc",10);
               BookingThread Thread2 = new BookingThread(bt,"def",3);
               BookingThread Thread3 = new BookingThread(bt,"ghi",6);
               Thread1.start();
               Thread2.start();
               Thread3.start();
         }
}