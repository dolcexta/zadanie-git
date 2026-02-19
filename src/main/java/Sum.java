public class Sum {
    public static void main(String[] args) {
        double sum = 0.0;

        for (String arg : args) {
            if (isParsableDouble(arg)) {
                sum += Double.parseDouble(arg);
            }
        }

        System.out.println(sum);
    }
    private static boolean isParsableDouble(String str) {
        if (str == null || str.isBlank()) {
            return false;
        }
        try {
            Double.parseDouble(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}