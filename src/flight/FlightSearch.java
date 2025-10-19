package flight;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * FlightSearch
 *
 * Validates flight search parameters according to assignment rules.
 * Attributes are updated ONLY when all validations succeed.
 *
 * Validation rules implemented:
 * 1) Total passengers (adults+children+infants) between 1 and 9 inclusive.
 * 2) Children cannot be seated in emergency row or first class.
 * 3) Infants cannot be seated in emergency row or business class.
 * 4) Up to 2 children per adult.
 * 5) Each infant must have one adult (infants <= adults).
 * 6) Departure and destination airport codes: non-null, length 3, different.
 * 7) Dates parseable as ISO (YYYY-MM-DD) and returnDate must be after
 * departureDate.
 * 8) Passenger counts cannot be negative.
 * 9) seatingClass must be "economy", "business", or "first" (case-insensitive).
 * 10) emergencyRowSeating is allowed only if seatingClass is economy.
 */
public class FlightSearch {

    // Stored attributes (only set if input valid)
    private String departureDate;
    private String departureAirportCode;
    private boolean emergencyRowSeating;
    private String returnDate;
    private String destinationAirportCode;
    private String seatingClass;
    private int adultPassengerCount;
    private int childPassengerCount;
    private int infantPassengerCount;

    /**
     * Validate inputs and set attributes on success.
     *
     * All string inputs are handled case-insensitively, but attributes are stored
     * exactly as provided (no forced lowercase) so tests that check stored values
     * must match inputs.
     *
     * @return true if inputs valid and attributes initialized; false otherwise
     */
    public boolean runFlightSearch(String departureDate,
            String departureAirportCode,
            boolean emergencyRowSeating,
            String returnDate,
            String destinationAirportCode,
            String seatingClass,
            int adultPassengerCount,
            int childPassengerCount,
            int infantPassengerCount) {

        // Keep a validation flag. If any check fails, we will return false and
        // NOT modify attributes.
        boolean valid = true;

        // --------- Basic null checks & normalisation ----------
        // Normalize strings for validation (avoid NPE)
        String depAirportNorm = (departureAirportCode == null) ? null : departureAirportCode.trim();
        String destAirportNorm = (destinationAirportCode == null) ? null : destinationAirportCode.trim();
        String seatClassNorm = (seatingClass == null) ? null : seatingClass.trim().toLowerCase();

        // --------- Condition 8: Passenger counts cannot be negative ----------
        if (adultPassengerCount < 0 || childPassengerCount < 0 || infantPassengerCount < 0) {
            valid = false;
        }

        // --------- Condition 1: Total passengers 1..9 ----------
        int totalPassengers = adultPassengerCount + childPassengerCount + infantPassengerCount;
        if (totalPassengers < 1 || totalPassengers > 9) {
            valid = false;
        }

        // --------- Condition 6: Airport codes: non-null, length 3, different
        // ----------
        if (depAirportNorm == null || destAirportNorm == null ||
                depAirportNorm.length() != 3 || destAirportNorm.length() != 3) {
            valid = false;
        } else {
            // Compare case-insensitive to avoid simple-case mismatches
            if (depAirportNorm.equalsIgnoreCase(destAirportNorm)) {
                valid = false;
            }
        }

        // --------- Condition 9: seatingClass must be one of economy/business/first
        // ----------
        if (!("economy".equals(seatClassNorm) || "business".equals(seatClassNorm) || "first".equals(seatClassNorm))) {
            valid = false;
        }

        // --------- Condition 10: Only economy can have emergency row ----------
        if (emergencyRowSeating && !"economy".equals(seatClassNorm)) {
            valid = false;
        }

        // --------- Condition 2: Children cannot be in emergency row or first class
        // ----------
        if (childPassengerCount > 0) {
            if (emergencyRowSeating)
                valid = false;
            if ("first".equals(seatClassNorm))
                valid = false;
        }

        // --------- Condition 3: Infants cannot be in emergency row or business class
        // ----------
        if (infantPassengerCount > 0) {
            if (emergencyRowSeating)
                valid = false;
            if ("business".equals(seatClassNorm))
                valid = false;
        }

        // --------- Condition 4: Max 2 children per adult ----------
        if (adultPassengerCount == 0 && childPassengerCount > 0) {
            // zero adults but children exist -> invalid
            valid = false;
        } else {
            if (childPassengerCount > adultPassengerCount * 2) {
                valid = false;
            }
        }

        // --------- Condition 5: Each infant must be accompanied by one adult
        // ----------
        if (infantPassengerCount > adultPassengerCount) {
            valid = false;
        }

        // --------- Condition 7: Date parsing and order (returnDate must be after
        // departureDate) ----------
        try {
            // require non-null dates
            if (departureDate == null || returnDate == null) {
                valid = false;
            } else {
                LocalDate dep = LocalDate.parse(departureDate); // will throw if bad format
                LocalDate ret = LocalDate.parse(returnDate); // will throw if bad format
                if (!ret.isAfter(dep)) {
                    valid = false;
                }
            }
        } catch (DateTimeParseException e) {
            // invalid date format -> fail validation
            valid = false;
        } catch (Exception e) {
            valid = false;
        }

        // If everything valid, initialize attributes; otherwise leave object unchanged.
        if (valid) {
            this.departureDate = departureDate;
            this.departureAirportCode = departureAirportCode;
            this.emergencyRowSeating = emergencyRowSeating;
            this.returnDate = returnDate;
            this.destinationAirportCode = destinationAirportCode;
            this.seatingClass = seatingClass;
            this.adultPassengerCount = adultPassengerCount;
            this.childPassengerCount = childPassengerCount;
            this.infantPassengerCount = infantPassengerCount;
            return true;
        } else {
            return false;
        }
    }

    // ---------- Getters used by tests ----------
    public String getDepartureDate() {
        return departureDate;
    }

    public String getDepartureAirportCode() {
        return departureAirportCode;
    }

    public boolean isEmergencyRowSeating() {
        return emergencyRowSeating;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public String getDestinationAirportCode() {
        return destinationAirportCode;
    }

    public String getSeatingClass() {
        return seatingClass;
    }

    public int getAdultPassengerCount() {
        return adultPassengerCount;
    }

    public int getChildPassengerCount() {
        return childPassengerCount;
    }

    public int getInfantPassengerCount() {
        return infantPassengerCount;
    }
}
