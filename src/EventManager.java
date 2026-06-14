// Manages all event operations
class EventManager {
    private Event[] events = new Event[10];
    private int count = 0;
    
    // Add Event
    public void addEvent(Event event) {
        if(count == events.length){
            System.out.println("Storage Full");
            return;
        }
        
        events[count] = event;
        count++;
        System.out.println("Event Added Successfully");
    }
    
    // Display All Events
    public void displayAllEvents() {
        for(int i=0; i<count; i++) {
            events[i].displayDetails();
        }
    }
    
    // Search Event By ID
    public void searchEvent(int id) {
        for(int i=0; i<count; i++){
            if(events[i].getEventId() == id) {
                events[i].displayDetails();
                return;
            }
        }
        System.out.println("Event Not Found");
    }
    
    // Update Event
    public void updateEvent(int id, String name, String date, String venue) {
        for(int i=0; i<count; i++) {
            if(events[i].getEventId() == id) {
                events[i].setEventName(name);
                events[i].setEventDate(date);
                events[i].setEventVenue(venue);
                System.out.println("Event Updated Successfully");
                return;
            }
        }
        System.out.println("Event Not Found");
    }
    
    // Delete Event
    public void deleteEvent(int id) {
        for(int i=0; i<count; i++) {
            if(events[i].getEventId() == id) {
                
                for(int j=i; j<count-1; j++) {
                    events[j] = events[j + 1];
                }
                count --;
                System.out.println("Event Deleted Successfully");
                return;
            }
        }
        System.out.println("Event Not Found");
    }
}