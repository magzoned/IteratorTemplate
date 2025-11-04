import java.time.LocalDateTime;

public class Request {
    private String address;
    private int apartment;
    private LocalDateTime timeReceived;
    private int urgency;


    public Request(String address, int apartment, LocalDateTime timeReceived, int urgency) {
        this.address = address;
        this.apartment = apartment;
        this.timeReceived = timeReceived;
        this.urgency = urgency;
    }

    public String getAddress() { return address; }

    public int getApartment() { return apartment; }

    public LocalDateTime getTimeReceived() { return timeReceived; }

    public int getUrgency() { return urgency; }


    @Override
    public String toString(){
        return address + "| кв." + apartment + "| срочность= " + urgency + "| время= " + timeReceived;
    }

}
