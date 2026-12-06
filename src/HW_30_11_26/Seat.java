package HW_30_11_26;

public class Seat {
    private final int number;
    private boolean reserved;

    public Seat(int number){
        this.number = number;
    }

    public int getNumber(){
        return number;
    }

    public boolean isReserved(){
        return this.reserved;
    }

    public boolean reserve(){
        if(this.reserved)
            return false;
        else {
            this.reserved = true;
            return true;
        }
    }

    public boolean cancelReservation(){
        if(this.reserved == true){
            this.reserved = false;
            return true;
        }
        else
            return false;
    }
}
