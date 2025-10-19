FlightSearch Project

Instructions to Run in VS Code:

1. Open VS Code.
2. Click File > Open Folder > select 'FlightSearchProject'.
3. Inside src/flight, open FlightSearchTest.java.
4. Click the green "Run" (▶️ Flask icon) at the top-right corner.
   - OR use Terminal → Run:
       javac src/flight/FlightSearch.java src/flight/FlightSearchTest.java
       java -cp src flight.FlightSearchTest
5. View outputs in the terminal.

Expected Results:
- Test 1: true (valid search)
- Tests 2–6: false (invalid due to validation failures)
