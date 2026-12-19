package restaurant;

public class Table {
    private int number;
    private int seats;
    private boolean reserved;

    public Table() {
        this(1, 2, false);
    }

    public Table(int number, int seats, boolean reserved) {
        this.setNumber(number);
        this.setSeats(seats);
        this.setReserved(reserved);
    }

    public int getNumber() { return this.number; }
    public void setNumber(int number) {
        this.number = number > 0 ? number : 1;
    }

    public int getSeats() { return this.seats; }
    public void setSeats(int seats) {
        this.seats = seats > 0 ? seats : 2;
    }

    public boolean isReserved() { return this.reserved; }
    public void setReserved(boolean reserved) { this.reserved = reserved; }

    public boolean canSeat(int guests) {
        return !this.reserved && guests > 0 && guests <= this.seats;
    }

    public boolean reserve(int guests) {
        if (!this.canSeat(guests)) {
            return false;
        }
        this.reserved = true;
        return true;
    }

    public void release() {
        this.reserved = false;
    }
}
