package P1;// InMemoryStorage.java (UPDATED for Stack-like LIFO order)
import java.util.*;

public class InMemoryStorage implements IContactStorage {
    // Using LinkedList to maintain insertion order with easy insertion at beginning
    private final LinkedList<Contact> contactsList;
    private final Map<String, Contact> phoneToContactMap;

    public InMemoryStorage() {
        this.contactsList = new LinkedList<>();
        this.phoneToContactMap = new HashMap<>();
    }

    @Override
    public boolean addContact(Contact contact) {
        if (phoneToContactMap.containsKey(contact.getPhoneNumber())) {
            return false; // Contact already exists
        }
        
        // Add contact at the BEGINNING (like stack push) for LIFO display
        contactsList.addFirst(contact);
        phoneToContactMap.put(contact.getPhoneNumber(), contact);
        return true;
    }

    @Override
    public Contact searchContact(String phoneNumber) {
        return phoneToContactMap.get(phoneNumber);
    }

    @Override
    public boolean deleteContact(String phoneNumber) {
        Contact contact = phoneToContactMap.remove(phoneNumber);
        if (contact != null) {
            contactsList.remove(contact);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateContact(String oldPhoneNumber, Contact updatedContact) {
        if (!phoneToContactMap.containsKey(oldPhoneNumber)) {
            return false;
        }
        
        // Remove old contact
        Contact oldContact = phoneToContactMap.remove(oldPhoneNumber);
        contactsList.remove(oldContact);
        
        // Add updated contact at the BEGINNING (top)
        contactsList.addFirst(updatedContact);
        phoneToContactMap.put(updatedContact.getPhoneNumber(), updatedContact);
        return true;
    }

    @Override
    public Collection<Contact> getAllContacts() {
        // Returns contacts in LIFO order (newest first at top)
        return new ArrayList<>(contactsList);
    }
}