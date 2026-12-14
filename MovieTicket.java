public class MovieTicket {
    String moviename;
    int seatnumber;
    double price;

    MovieTicket(String name, int seat,double ticketprice)
    {
        moviename = name;
        seatnumber = seat;
        price = ticketprice;
    }

    void TicketDetails()
    {
        System.out.println("Movie name:"+moviename);
        System.out.println("Seat number:"+seatnumber);
        System.out.println("Ticket price:"+price);
    }

    public static void main(String[]args)
    {
        MovieTicket ticket1 = new MovieTicket("spider man", 13,299);
        MovieTicket ticket2 = new MovieTicket("avengers", 26,399);
        ticket1.TicketDetails();
        ticket2.TicketDetails();
    }
}
