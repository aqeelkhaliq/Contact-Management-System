package P1;

import java.util.*;

public class ContactManager {
    private final IContactStorage storage;
    private final IHistoryManager historyManager;
    private final INotificationService notificationService;
    private final IRelationshipManager relationshipManager;
    private final ContactTrie contactTrie;

    public ContactManager(IContactStorage storage, IHistoryManager historyManager,
                         INotificationService notificationService,
                         IRelationshipManager relationshipManager, ContactTrie contactTrie) {
        this.storage = storage;
        this.historyManager = historyManager;
        this.notificationService = notificationService;
        this.relationshipManager = relationshipManager;
        this.contactTrie = contactTrie;
        
        // Initialize with welcome messages
        historyManager.recordAction("System: Contact Management System initialized");
        notificationService.enqueueNotification("System: Welcome to Professional Contact Management System");
    }

    public boolean addNewContact(Contact contact) {
        // Simple validation
        if (contact.getName() == null || contact.getName().trim().isEmpty() ||
            contact.getPhoneNumber() == null || contact.getPhoneNumber().trim().isEmpty()) {
            return false;
        }
        
        // Check if contact already exists
        if (storage.searchContact(contact.getPhoneNumber()) != null) {
            return false;
        }
        
        // Add the contact
        boolean success = storage.addContact(contact);
        
        if (success) {
            historyManager.recordAction("Added contact: " + contact.getName() + " (" + contact.getPhoneNumber() + ")");
            notificationService.enqueueNotification("Success: Contact '" + contact.getName() + "' added");
            contactTrie.insert(contact.getName(), contact.getPhoneNumber());
        }
        
        return success;
    }

    public boolean removeContact(String phone) {
        Contact contact = storage.searchContact(phone);
        if (contact == null) {
            return false;
        }
        
        boolean success = storage.deleteContact(phone);
        
        if (success) {
            historyManager.recordAction("Removed contact: " + contact.getName() + " (" + phone + ")");
            notificationService.enqueueNotification("Alert: Contact '" + contact.getName() + "' removed");
            
            // Rebuild trie
            contactTrie.rebuildTrie(storage.getAllContacts());
        }
        
        return success;
    }

    public boolean modifyContact(String oldPhone, Contact updatedContact) {
        // Check if old contact exists
        Contact oldContact = storage.searchContact(oldPhone);
        if (oldContact == null) {
            return false;
        }
        
        // Check if new phone already exists (unless it's the same contact)
        if (!oldPhone.equals(updatedContact.getPhoneNumber())) {
            if (storage.searchContact(updatedContact.getPhoneNumber()) != null) {
                return false;
            }
        }
        
        // Update the contact
        boolean success = storage.updateContact(oldPhone, updatedContact);
        
        if (success) {
            historyManager.recordAction("Updated contact: " + oldContact.getName() + 
                " (" + oldPhone + ") → " + updatedContact.getName() + " (" + updatedContact.getPhoneNumber() + ")");
            
            notificationService.enqueueNotification("Success: Contact updated from '" + 
                oldContact.getName() + "' to '" + updatedContact.getName() + "'");
            
            // Rebuild trie
            contactTrie.rebuildTrie(storage.getAllContacts());
        }
        
        return success;
    }

    public void addRelationship(String phone1, String phone2, String type) {
        Contact contact1 = storage.searchContact(phone1);
        Contact contact2 = storage.searchContact(phone2);
        
        if (contact1 == null || contact2 == null) {
            return;
        }
        
        if (phone1.equals(phone2)) {
            return;
        }
        
        relationshipManager.addRelationship(phone1, phone2, type);
        
        historyManager.recordAction("Added relationship: " + contact1.getName() + 
            " ↔ " + contact2.getName() + " (" + type + ")");
        
        notificationService.enqueueNotification("Success: Added '" + type + 
            "' relationship between " + contact1.getName() + " and " + contact2.getName());
    }

    public List<Contact> getRelatedContacts(String phone) {
        Contact contact = storage.searchContact(phone);
        if (contact == null) {
            return new ArrayList<>();
        }
        
        return relationshipManager.getRelatedContacts(phone, storage);
    }

    public String getRelationshipType(String phone1, String phone2) {
        return relationshipManager.getRelationshipType(phone1, phone2);
    }

    public Contact findContact(String phone) {
        return storage.searchContact(phone);
    }

    // Search contact by name (case-insensitive)
    public List<Contact> searchContactsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchTerm = name.trim().toLowerCase();
        List<Contact> results = new ArrayList<>();
        Collection<Contact> allContacts = storage.getAllContacts();
        
        for (Contact contact : allContacts) {
            if (contact.getName().toLowerCase().contains(searchTerm)) {
                results.add(contact);
            }
        }
        
        return results;
    }

    // Get all contacts
    public Collection<Contact> retrieveAllContacts() {
        return storage.getAllContacts();
    }

    // Getters for system components
    public IHistoryManager getHistoryManager() { 
        return historyManager; 
    }
    
    public INotificationService getNotificationService() { 
        return notificationService; 
    }
    
    public IRelationshipManager getRelationshipManager() { 
        return relationshipManager; 
    }
}