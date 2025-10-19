package flight;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FlightSearchTest {

    private FlightSearch fs;

    @BeforeEach
    public void setUp() {
        fs = new FlightSearch();
    }

    // 1. Valid input -> should return true and initialize attributes
    @Test
    public void testValidInputs_initializeAttributes() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", false,
                "2025-10-25", "del", "economy",
                2, 2, 1);

        assertTrue(ok);
        assertEquals("2025-10-20", fs.getDepartureDate());
        assertEquals("maa", fs.getDepartureAirportCode());
        assertFalse(fs.isEmergencyRowSeating());
        assertEquals("2025-10-25", fs.getReturnDate());
        assertEquals("del", fs.getDestinationAirportCode());
        assertEquals("economy", fs.getSeatingClass());
        assertEquals(2, fs.getAdultPassengerCount());
        assertEquals(2, fs.getChildPassengerCount());
        assertEquals(1, fs.getInfantPassengerCount());
    }

    // 2. Total passengers > 9 -> should return false and not change attributes
    @Test
    public void testTooManyPassengers_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", false,
                "2025-10-25", "del", "economy",
                6, 3, 1 // total 10
        );
        assertFalse(ok);
        // attributes must remain unset (default null/0)
        assertNull(fs.getDepartureDate());
        assertNull(fs.getDepartureAirportCode());
        assertEquals(0, fs.getAdultPassengerCount());
    }

    // 3. No passengers -> false
    @Test
    public void testNoPassengers_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", false,
                "2025-10-25", "del", "economy",
                0, 0, 0);
        assertFalse(ok);
        assertNull(fs.getDepartureDate());
    }

    // 4. Children in first class -> false
    @Test
    public void testChildrenInFirstClass_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", false,
                "2025-10-25", "del", "first",
                2, 1, 0);
        assertFalse(ok);
        assertNull(fs.getDepartureAirportCode());
    }

    // 5. Infants in business class -> false
    @Test
    public void testInfantsInBusiness_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", false,
                "2025-10-25", "del", "business",
                1, 0, 1);
        assertFalse(ok);
        assertNull(fs.getSeatingClass());
    }

    // 6. Too many children per adult -> false
    @Test
    public void testTooManyChildrenPerAdult_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", false,
                "2025-10-25", "del", "economy",
                1, 3, 0);
        assertFalse(ok);
        assertEquals(0, fs.getChildPassengerCount());
    }

    // 7. More infants than adults -> false
    @Test
    public void testMoreInfantsThanAdults_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", false,
                "2025-10-25", "del", "economy",
                1, 0, 2);
        assertFalse(ok);
        assertEquals(0, fs.getInfantPassengerCount());
    }

    // 8. Emergency row in non-economy -> false
    @Test
    public void testEmergencyRowInBusiness_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", true,
                "2025-10-25", "del", "business",
                2, 0, 0);
        assertFalse(ok);
        assertNull(fs.getSeatingClass());
    }

    // 9. Children in emergency row -> false
    @Test
    public void testChildrenInEmergencyRow_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", true,
                "2025-10-25", "del", "economy",
                2, 1, 0);
        assertFalse(ok);
        assertNull(fs.getDepartureDate());
    }

    // 10. Infants in emergency row -> false
    @Test
    public void testInfantsInEmergencyRow_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", true,
                "2025-10-25", "del", "economy",
                2, 0, 1);
        assertFalse(ok);
        assertNull(fs.getDepartureAirportCode());
    }

    // 11. Invalid date (return before departure) -> false
    @Test
    public void testInvalidDates_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-25", "maa", false,
                "2025-10-20", "del", "economy",
                2, 0, 0);
        assertFalse(ok);
        assertNull(fs.getDepartureDate());
    }

    // 12. Invalid airport codes (same or wrong length) -> false
    @Test
    public void testInvalidAirportCodes_noChange() {
        boolean ok = fs.runFlightSearch(
                "2025-10-20", "maa", false,
                "2025-10-25", "maa", "economy",
                2, 0, 0);
        assertFalse(ok);
        assertNull(fs.getDepartureAirportCode());
    }
}
