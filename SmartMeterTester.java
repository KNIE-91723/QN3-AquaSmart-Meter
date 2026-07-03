public class SmartMeterTester {

    public static void main(String[] args) {
        System.out.println("====== RUNNING AQUASMART TESTS ======");
        testLoadTokenReopensClosedValve();
        testConsumptionBeyondCreditClosesValve();
    }

    // --- TEST 1 ---
    public static void testLoadTokenReopensClosedValve() {
        System.out.print("Test 1: Load Token Re-opens Closed Valve -> ");
        
        SmartMeter meter = new SmartMeter("M101", 0.0);
        
        // Initial state check
        if (meter.isValveOpen()) {
            System.out.println("FAILED (Valve should be closed initially with 0 balance)");
            return;
        }

        // Action
        meter.loadToken(5000.0);

        // Verification
        if (meter.isValveOpen() && meter.getCreditBalance() == 5000.0) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }

    // --- TEST 2 ---
    public static void testConsumptionBeyondCreditClosesValve() {
        System.out.print("Test 2: Consumption Beyond Credit Closes Valve -> ");
        
        SmartMeter meter = new SmartMeter("M102", 100.0);
        
        // Action: Attempt to consume 3 litres costing UGX 150 (Only has UGX 100)
        boolean status = meter.recordConsumption(3.0);

        // Verification
        if (!status && meter.getCreditBalance() == 0.0 && !meter.isValveOpen()) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }
}

// --- Your SmartMeter Class ---
class SmartMeter {
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        this.valveOpen = openingCreditBalance > 0;
    }

    public double loadToken(double amount) {
        if (amount > 0) {
            this.creditBalance += amount;
            if (!this.valveOpen) {
                this.valveOpen = true;
            }
        }
        return this.creditBalance;
    }

    public boolean recordConsumption(double litres) {
        if (!this.valveOpen || litres <= 0) {
            return false;
        }

        double cost = litres * 50.0;

        if (this.creditBalance >= cost) {
            this.creditBalance -= cost;
            return true;
        } else {
            this.creditBalance = 0;
            this.valveOpen = false;
            return false;
        }
    }

    public double getCreditBalance() { return creditBalance; }
    public boolean isValveOpen() { return valveOpen; }
}