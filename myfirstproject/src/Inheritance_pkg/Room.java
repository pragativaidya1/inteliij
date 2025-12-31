package Inheritance_pkg;

public class Room {

        private int roomno;
        private String roomtype;
        private float pricepernight;

        public Room(int rno,String type,float price)
        {
            roomno = rno;
            roomtype = type;
            pricepernight = price;
        }

        public float getPricepernight() {
            return pricepernight;
        }

        public void setPricepernight(float pricepernight) {
            this.pricepernight = pricepernight;
        }

        public int getRoomno() {
            return roomno;
        }

        public void setRoomno(int roomno) {
            this.roomno = roomno;
        }

        public String getRoomtype() {
            return roomtype;
        }

        public void setRoomtype(String roomtype) {
            this.roomtype = roomtype;
}
    }