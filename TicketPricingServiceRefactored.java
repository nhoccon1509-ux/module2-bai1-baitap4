public class TicketPricingServiceRefactored {

    private static final double BASE_PRICE = 100000;

    public static void main(String[] args) {

        TicketPricingServiceRefactored service = new TicketPricingServiceRefactored();

        System.out.println(service.calculatePrice(10, "Tuesday", false));
        System.out.println(service.calculatePrice(25, "Sunday", true));
        System.out.println(service.calculatePrice(65, "Friday", false));
    }

    public double calculatePrice(int age, String dayOfWeek, boolean isMember) {

        // Guard Clauses
        if (age <= 0) {
            return -1;
        }

        if (dayOfWeek == null || dayOfWeek.isBlank()) {
            return -1;
        }

        // Happy Tuesday
        if (dayOfWeek.equalsIgnoreCase("Tuesday")) {
            return BASE_PRICE * 0.5;
        }

        // Base Multiplier theo độ tuổi
        double multiplier;

        if (age <= 12) {
            multiplier = 0.7;
        } else if (age >= 60) {
            multiplier = 0.6;
        } else {
            multiplier = switch (dayOfWeek.toLowerCase()) {
                case "saturday", "sunday" -> 1.2;
                default -> 1.0;
            };
        }

        double price = BASE_PRICE * multiplier;

        // VIP Discount
        if (isMember) {
            if (age <= 12) {
                price -= 10000;
            } else if (age < 60) {
                price *= 0.9;
            }
        }

        return price;
    }
}