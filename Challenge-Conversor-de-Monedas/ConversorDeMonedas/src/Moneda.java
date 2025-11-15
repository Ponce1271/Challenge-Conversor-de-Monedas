
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import javax.net.ssl.HttpsURLConnection;
import java.io.InputStreamReader;
import java.net.URL;

public class Moneda {
    private static final String API_KEY= "feff0ef38f7d6c332ffe0d29";
    private static  final  String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static double conversor (String monedaNacional, String monedaExtranjera, double monto) {
        try {
            String urlStr = API_URL + monedaNacional;
            URL url = new URL(urlStr);
            HttpsURLConnection request = (HttpsURLConnection) url.openConnection();
            request.connect();

            Gson gson = new Gson();
            JsonObject json= gson.fromJson(new InputStreamReader(request.getInputStream()), JsonObject.class);
            JsonObject conversionRates = json.getAsJsonObject("conversion_rates");
            if (conversionRates.has(monedaExtranjera)) {
                double rate = conversionRates.get(monedaExtranjera).getAsDouble();
                return  rate * monto;
            } else {
                System.out.println("Moneda no valida");
            }
        } catch (Exception e) {
            System.out.println("Error al conectar con la API: " + e.getMessage());
        }
        return 0.0;
    }
}
