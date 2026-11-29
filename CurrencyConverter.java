import java.util.*;
import java.net.*;
import java.net.http.*;
import java.io.*;
import java.util.regex.*;
public class CurrencyConverter {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try{
            Map<String,String>symbols=Map.of(
               "USD", "$ ",
                "BDT", "৳ ",
                "EUR", "€ ",
                "GBP", "£ ",
                "INR", "₹ ",
                "JPY", "¥ ",
                "CAD", "C$ ",
                "AUD", "A$ " 
            );
            System.out.println("========Currency Converter=====");
            System.out.print("Enter Base Currency Symbols(e.g. USD): ");
            String base=sc.next().toUpperCase();
            System.out.print("Enter Target Currency Symbols(e.g. USD): ");
            String target=sc.next().toUpperCase();
            System.out.print("Enter Amount: ");
            double amount=sc.nextDouble();
            if(!base.matches("[A-Z]{3}")||!target.matches("[A-Z]{3}")){
                System.out.println("Invalid currency code!");
                return;
            }
            if(amount<=0){
                System.out.println("Invalid!");
                return;
            }
            double rate;
            if(base.equals(target)){
                rate=1.0;
            }
            else{
                HttpClient client=HttpClient.newHttpClient();
                
                String url = "https://api.frankfurter.dev/v2/rate/"+ base + "/"+ target;
                
                HttpRequest request=HttpRequest.newBuilder()
                 .uri(URI.create(url))
                 .GET()
                 .build();

                HttpResponse<String>response=client.send(request,HttpResponse.BodyHandlers.ofString());
                if(response.statusCode()!=200){
                    System.out.println("Currency not supported or API error!");
                    return;
                }
                String json=response.body();
                Pattern pattern =Pattern.compile("\"rate\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)");
                Matcher matcher=pattern.matcher(json);

                if(matcher.find()){
                    rate=Double.parseDouble(matcher.group(1));
                }
                else{
                    System.out.println("Exchange rate not found!");
                    return;
                }

            }
            double convertedAmount=amount*rate;
            String symbol=symbols.getOrDefault(target, target+" ");

            System.out.println("\n===== Conversion Result =====");
            System.out.println("Base Currency: " + base);
            System.out.println("Target Currency: " + target);
            System.out.println("Exchange Rate: " + rate);
            System.out.printf("Converted Amount: %s%.2f%n",symbol, convertedAmount);
        }
        catch(IOException e){
           System.out.println("Network error: " + e.getMessage());
 
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.println("Request interrupted!");
        }
        catch(Exception e){
            System.out.println("Invalid input: " + e.getMessage());

        }
        finally{
            sc.close();
        }
    }
}
