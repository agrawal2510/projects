import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverterApp {

    private static final String API_KEY = "YOUR_API_KEY_HERE";
    private static final String API_URL_TEMPLATE =
            "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter base currency code (e.g., USD): ");
        String base = scanner.next().toUpperCase().trim();

        System.out.print("Enter target currency code (e.g., EUR): ");
        String target = scanner.next().toUpperCase().trim();

        Double rate = fetchExchangeRate(base, target);
        if (rate == null) {
            System.out.println("Could not fetch rate.");
            return;
        }

        System.out.print("Enter amount in " + base + ": ");
        double amount = scanner.nextDouble();

        double converted = amount * rate;

        System.out.printf("%s %.2f = %s %.2f%n",
                base, amount, target, converted);
    }

    private static Double fetchExchangeRate(String base, String target) {
        try {
            String urlStr = API_URL_TEMPLATE + base;
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.connect();

            Scanner sc = new Scanner(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (sc.hasNext()) sb.append(sc.nextLine());
            sc.close();

            String json = sb.toString();

            // crude parsing: look for "TARGET":value
            String search = "\"" + target + "\":";
            int index = json.indexOf(search);
            if (index == -1) return null;

            int start = index + search.length();
            int end = json.indexOf(",", start);
            if (end == -1) end = json.indexOf("}", start);

            return Double.parseDouble(json.substring(start, end));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}
