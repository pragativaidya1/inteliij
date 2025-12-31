package Inheritance_pkg;

public class HotelBooking extends Room{

        private boolean isbook;

        public HotelBooking(int rno,String type,float price)
        {
            super(rno, type, price);
            isbook = false;
        }

        public void bookRoom()
        {
            isbook = true;
        }

        public void cancelRoom()
        {
            isbook = false;
        }

        public String getBookingStatus()
        {
            if(isbook == true)
            {
                return "Booked";
            }
            else
            {
                return "Available";
 }
    }





     }


