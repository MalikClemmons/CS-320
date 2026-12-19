import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;

class ContactServiceTest {
    private ContactService service;
    private Contact first;
    private Contact second;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        first = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        second = new Contact("ID2", "Jane", "Jones", "9876543210", "456 Oak Street");
        service.addContact(first);
        service.addContact(second);
    }

    @Test
    void addsContactsWithDifferentIds() {
        assertSame(first, service.getContact("ID1"));
        assertSame(second, service.getContact("ID2"));
    }

    @Test
    void rejectsDuplicateIdWithoutReplacingOriginal() {
        Contact duplicate = new Contact("ID1", "Other", "Person", "1111111111", "Other address");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
        assertSame(first, service.getContact("ID1"));
    }

    @Test
    void rejectsNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void deletesOnlyRequestedContact() {
        service.deleteContact("ID1");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("ID1"));
        assertSame(second, service.getContact("ID2"));
    }

    @Test
    void canReuseDeletedId() {
        service.deleteContact("ID1");
        Contact replacement = new Contact("ID1", "New", "Person", "1111111111", "New address");
        service.addContact(replacement);
        assertSame(replacement, service.getContact("ID1"));
    }

    @Test
    void serviceInstancesHaveSeparateStorage() {
        ContactService other = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> other.getContact("ID1"));
    }

    @Test
    void rejectsMissingGetContact() {
        assertThrows(IllegalArgumentException.class, () -> service.getContact("missing"));
        assertSame(first, service.getContact("ID1"));
    }

    @Test
    void rejectsMissingDeleteContact() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("missing"));
        assertSame(first, service.getContact("ID1"));
    }

    @Test
    void rejectsNullGetContact() {
        assertThrows(IllegalArgumentException.class, () -> service.getContact(null));
        assertSame(first, service.getContact("ID1"));
    }

    @Test
    void rejectsNullDeleteContact() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
        assertSame(first, service.getContact("ID1"));
    }

    @Test
    void updatesOnlyRequestedFirstName() {
        service.updateFirstName("ID1", "yyyyyyyyyy");
        assertEquals("yyyyyyyyyy", service.getContact("ID1").getFirstName());
        assertEquals("ID1", first.getContactId());
        assertEquals("Smith", first.getLastName());
        assertEquals("0123456789", first.getPhone());
        assertEquals("123 Main Street", first.getAddress());
        assertEquals("Jane", second.getFirstName());
        assertEquals("Jones", second.getLastName());
        assertEquals("9876543210", second.getPhone());
        assertEquals("456 Oak Street", second.getAddress());
    }

    @Test
    void rejectsMissingIdForFirstName() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("missing", "yyyyyyyyyy"));
    }

    @Test
    void rejectsNullIdForFirstName() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(null, "yyyyyyyyyy"));
    }

    @Test
    void rejectsInvalidFirstNameUpdate1() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("ID1", null));
        assertEquals("Malik", first.getFirstName());
    }

    @Test
    void rejectsInvalidFirstNameUpdate2() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("ID1", "xxxxxxxxxxx"));
        assertEquals("Malik", first.getFirstName());
    }

    @Test
    void updatesOnlyRequestedLastName() {
        service.updateLastName("ID1", "yyyyyyyyyy");
        assertEquals("yyyyyyyyyy", service.getContact("ID1").getLastName());
        assertEquals("ID1", first.getContactId());
        assertEquals("Malik", first.getFirstName());
        assertEquals("0123456789", first.getPhone());
        assertEquals("123 Main Street", first.getAddress());
        assertEquals("Jane", second.getFirstName());
        assertEquals("Jones", second.getLastName());
        assertEquals("9876543210", second.getPhone());
        assertEquals("456 Oak Street", second.getAddress());
    }

    @Test
    void rejectsMissingIdForLastName() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("missing", "yyyyyyyyyy"));
    }

    @Test
    void rejectsNullIdForLastName() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(null, "yyyyyyyyyy"));
    }

    @Test
    void rejectsInvalidLastNameUpdate1() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("ID1", null));
        assertEquals("Smith", first.getLastName());
    }

    @Test
    void rejectsInvalidLastNameUpdate2() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("ID1", "xxxxxxxxxxx"));
        assertEquals("Smith", first.getLastName());
    }

    @Test
    void updatesOnlyRequestedPhone() {
        service.updatePhone("ID1", "1111111111");
        assertEquals("1111111111", service.getContact("ID1").getPhone());
        assertEquals("ID1", first.getContactId());
        assertEquals("Malik", first.getFirstName());
        assertEquals("Smith", first.getLastName());
        assertEquals("123 Main Street", first.getAddress());
        assertEquals("Jane", second.getFirstName());
        assertEquals("Jones", second.getLastName());
        assertEquals("9876543210", second.getPhone());
        assertEquals("456 Oak Street", second.getAddress());
    }

    @Test
    void rejectsMissingIdForPhone() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("missing", "1111111111"));
    }

    @Test
    void rejectsNullIdForPhone() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone(null, "1111111111"));
    }

    @Test
    void rejectsInvalidPhoneUpdate1() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID1", null));
        assertEquals("0123456789", first.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate2() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID1", "123456789"));
        assertEquals("0123456789", first.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate3() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID1", "12345678901"));
        assertEquals("0123456789", first.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate4() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID1", "123456789a"));
        assertEquals("0123456789", first.getPhone());
    }

    @Test
    void updatesOnlyRequestedAddress() {
        service.updateAddress("ID1", "yyyyyyyyyyyyyyyyyyyyyyyyyyyyyy");
        assertEquals("yyyyyyyyyyyyyyyyyyyyyyyyyyyyyy", service.getContact("ID1").getAddress());
        assertEquals("ID1", first.getContactId());
        assertEquals("Malik", first.getFirstName());
        assertEquals("Smith", first.getLastName());
        assertEquals("0123456789", first.getPhone());
        assertEquals("Jane", second.getFirstName());
        assertEquals("Jones", second.getLastName());
        assertEquals("9876543210", second.getPhone());
        assertEquals("456 Oak Street", second.getAddress());
    }

    @Test
    void rejectsMissingIdForAddress() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("missing", "yyyyyyyyyyyyyyyyyyyyyyyyyyyyyy"));
    }

    @Test
    void rejectsNullIdForAddress() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress(null, "yyyyyyyyyyyyyyyyyyyyyyyyyyyyyy"));
    }

    @Test
    void rejectsInvalidAddressUpdate1() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("ID1", null));
        assertEquals("123 Main Street", first.getAddress());
    }

    @Test
    void rejectsInvalidAddressUpdate2() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("ID1", "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx"));
        assertEquals("123 Main Street", first.getAddress());
    }
}
