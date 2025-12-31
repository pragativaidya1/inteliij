package Inheritance_pkg;

public class Program {
    public static void main(String[]args){

                HotelBooking hotelBooking = new HotelBooking(10,"Delux",3000);

                System.out.println("rno is " + hotelBooking.getRoomno());
                System.out.println("Type is " + hotelBooking.getRoomtype());
                System.out.println("Price is " + hotelBooking.getPricepernight());
                System.out.println("Staus is " + hotelBooking.getBookingStatus());

                hotelBooking.bookRoom();
                System.out.println("rno is " + hotelBooking.getRoomno());
                System.out.println("Type is " + hotelBooking.getRoomtype());
                System.out.println("Price is " + hotelBooking.getPricepernight());
                System.out.println("Staus is " + hotelBooking.getBookingStatus());

                hotelBooking.cancelRoom();
                System.out.println();
                System.out.println("rno is " + hotelBooking.getRoomno());
                System.out.println("Type is " + hotelBooking.getRoomtype());
                System.out.println("Price is " + hotelBooking.getPricepernight());
                System.out.println("Staus is " + hotelBooking.getBookingStatus());


}
        }


