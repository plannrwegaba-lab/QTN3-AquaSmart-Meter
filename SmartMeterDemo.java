public class SmartMeterDemo {

    public static void main(String[] args) {

        SmartMeter meter = new SmartMeter("KIS001", 1000);

        System.out.println("Meter ID: " + meter.getMeterId());

        System.out.println("Balance: UGX " + meter.getCreditBalance());

        boolean result = meter.recordConsumption(10);

        System.out.println("Water Dispensed: " + result);

        System.out.println("Balance After Consumption: UGX "
                + meter.getCreditBalance());

        meter.loadToken(500);

        System.out.println("Balance After Loading Token: UGX "
                + meter.getCreditBalance());

        System.out.println("Valve Open: "
                + meter.isValveOpen());
    }
}
