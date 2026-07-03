public class SmartMeter {
    // i. Private fields
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // ii. Constructor
    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        // Open the valve initially if opening balance is positive
        this.valveOpen = openingCreditBalance > 0;
    }

    // iii. Method to load water credit token
    public double loadToken(double amount) {
        if (amount > 0) {
            this.creditBalance += amount;
            if (!this.valveOpen) {
                this.valveOpen = true; // Re-opens the valve if it was closed
            }
        }
        return this.creditBalance;
    }

    // iv. Method to record water consumption
    public boolean recordConsumption(double litres) {
        // If the valve is already closed, no water can be dispensed
        if (!this.valveOpen || litres <= 0) {
            return false;
        }

        double cost = litres * 50.0; // Each litre costs UGX 50

        if (this.creditBalance >= cost) {
            this.creditBalance -= cost;
            return true;
        } else {
            // Consumption beyond available credit wipes balance to 0 and closes valve
            this.creditBalance = 0;
            this.valveOpen = false;
            return false;
        }
    }

    // Getters for testing and validation
    public String getMeterId() { return meterId; }
    public double getCreditBalance() { return creditBalance; }
    public boolean isValveOpen() { return valveOpen; }
}