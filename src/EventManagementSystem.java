// Driver class for College Event Management System
public class EventManagementSystem {
    public static void main(String[] args) {
        EventManager manager = new EventManager();
        
        // Add Events
        manager.addEvent(new Event(101, "Tech Fest", "15-Aug-2026", "Auditorium"));
        
        manager.addEvent(new Event(102, "Cultural Night", "20-Aug-2026", "Open Ground"));
        
        manager.addEvent(new Event(103, "Hackthon", "25-Aug-2026", "Lab Block"));
        
        System.out.println("\n===== SEARCH EVENT =====");
        manager.searchEvent(102);

        System.out.println("\n===== UPDATE EVENT =====");
        manager.updateEvent(102, "Cultural Fest", "22-Aug-2026", "Main Auditorium");
        
        System.out.println("\n===== ALL EVENTS =====");
        manager.displayAllEvents();
        
        System.out.println("\n===== DELETE EVENT =====");
        manager.deleteEvent(102);
        
        System.out.println("\n===== EVENTS AFTER DELETE =====");
        manager.displayAllEvents();
    }
}