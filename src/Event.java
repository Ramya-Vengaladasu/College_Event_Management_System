// Represents a college event
class Event {
    private int eventId;
    private String eventName;
    private String eventDate;
    private String eventVenue;
    
    // Constructor
    Event(int eventId, String eventName, String eventDate, String eventVenue) {
        this.eventId = eventId;
        this.eventName =eventName;
        this.eventDate = eventDate;
        this.eventVenue = eventVenue;
    }
    
    // Getters
    public int getEventId() {
        return eventId;
    }
    
    public String getEventName() {
        return eventName;
    }
    
    public String getEventDate() {
        return eventDate;
    }
    
    public String getEventVenue() {
        return eventVenue;
    }
    
    // Setters
    public void setEventName(String eventName) {
        this.eventName = eventName;
    }
    
    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }
    
    public void setEventVenue(String eventVenue) {
        this.eventVenue = eventVenue;
    }
    
    // Display event details
    void displayDetails() {
        System.out.println(eventId + " | " + eventName + " | " + eventDate + " | " + eventVenue);
        System.out.println();
    }
}