import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void createsValidContact() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertEquals("ID1", contact.getContactId());
        assertEquals("Malik", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("0123456789", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void rejectsInvalidContactId1() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Malik", "Smith", "0123456789", "123 Main Street"));
    }

    @Test
    void rejectsInvalidContactId2() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("xxxxxxxxxxx", "Malik", "Smith", "0123456789", "123 Main Street"));
    }

    @Test
    void acceptsContactIdAtLimit() {
        Contact contact = new Contact("xxxxxxxxxx", "Malik", "Smith", "0123456789", "123 Main Street");
        assertEquals("xxxxxxxxxx", contact.getContactId());
    }

    @Test
    void rejectsInvalidFirstName1() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", null, "Smith", "0123456789", "123 Main Street"));
    }

    @Test
    void rejectsInvalidFirstName2() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "xxxxxxxxxxx", "Smith", "0123456789", "123 Main Street"));
    }

    @Test
    void acceptsFirstNameAtLimit() {
        Contact contact = new Contact("ID1", "xxxxxxxxxx", "Smith", "0123456789", "123 Main Street");
        assertEquals("xxxxxxxxxx", contact.getFirstName());
    }

    @Test
    void updatesFirstName() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        contact.setFirstName("yyyyyyyyyy");
        assertEquals("yyyyyyyyyy", contact.getFirstName());
        assertEquals("ID1", contact.getContactId());
    }

    @Test
    void rejectsInvalidFirstNameUpdate1() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertEquals("Malik", contact.getFirstName());
    }

    @Test
    void rejectsInvalidFirstNameUpdate2() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("xxxxxxxxxxx"));
        assertEquals("Malik", contact.getFirstName());
    }

    @Test
    void rejectsInvalidLastName1() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", null, "0123456789", "123 Main Street"));
    }

    @Test
    void rejectsInvalidLastName2() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "xxxxxxxxxxx", "0123456789", "123 Main Street"));
    }

    @Test
    void acceptsLastNameAtLimit() {
        Contact contact = new Contact("ID1", "Malik", "xxxxxxxxxx", "0123456789", "123 Main Street");
        assertEquals("xxxxxxxxxx", contact.getLastName());
    }

    @Test
    void updatesLastName() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        contact.setLastName("yyyyyyyyyy");
        assertEquals("yyyyyyyyyy", contact.getLastName());
        assertEquals("ID1", contact.getContactId());
    }

    @Test
    void rejectsInvalidLastNameUpdate1() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    void rejectsInvalidLastNameUpdate2() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("xxxxxxxxxxx"));
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    void rejectsInvalidPhone1() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", null, "123 Main Street"));
    }

    @Test
    void rejectsInvalidPhone2() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "123456789", "123 Main Street"));
    }

    @Test
    void rejectsInvalidPhone3() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "12345678901", "123 Main Street"));
    }

    @Test
    void rejectsInvalidPhone4() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "12345a7890", "123 Main Street"));
    }

    @Test
    void rejectsInvalidPhone5() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "12345 7890", "123 Main Street"));
    }

    @Test
    void rejectsInvalidPhone6() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "123-456789", "123 Main Street"));
    }

    @Test
    void rejectsInvalidPhone7() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "１２３４５６７８９０", "123 Main Street"));
    }

    @Test
    void rejectsInvalidPhone8() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "", "123 Main Street"));
    }

    @Test
    void acceptsPhoneAtLimit() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "1111111111", "123 Main Street");
        assertEquals("1111111111", contact.getPhone());
    }

    @Test
    void updatesPhone() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        contact.setPhone("9876543210");
        assertEquals("9876543210", contact.getPhone());
        assertEquals("ID1", contact.getContactId());
    }

    @Test
    void rejectsInvalidPhoneUpdate1() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate2() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789"));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate3() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345678901"));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate4() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345a7890"));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate5() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345 7890"));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate6() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123-456789"));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate7() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("１２３４５６７８９０"));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate8() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(""));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void rejectsInvalidAddress1() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "0123456789", null));
    }

    @Test
    void rejectsInvalidAddress2() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Malik", "Smith", "0123456789", "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx"));
    }

    @Test
    void acceptsAddressAtLimit() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
        assertEquals("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx", contact.getAddress());
    }

    @Test
    void updatesAddress() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        contact.setAddress("yyyyyyyyyyyyyyyyyyyyyyyyyyyyyy");
        assertEquals("yyyyyyyyyyyyyyyyyyyyyyyyyyyyyy", contact.getAddress());
        assertEquals("ID1", contact.getContactId());
    }

    @Test
    void rejectsInvalidAddressUpdate1() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void rejectsInvalidAddressUpdate2() {
        Contact contact = new Contact("ID1", "Malik", "Smith", "0123456789", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx"));
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void idIsFinalAndHasNoSetter() {
        assertTrue(java.lang.reflect.Modifier.isFinal(
            assertDoesNotThrow(() -> Contact.class.getDeclaredField("contactId")).getModifiers()));
        assertThrows(NoSuchMethodException.class, () ->
            Contact.class.getMethod("setContactId", String.class));
    }
}
