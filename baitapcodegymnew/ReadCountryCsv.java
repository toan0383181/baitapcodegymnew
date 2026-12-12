import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadCountryCsv {
    private static final String FILE_PATH = "countries.csv";
    public static void main (String[] args){
        List<Country> countries = readCountries(FILE_PATH);
        System.out.println("Danh sach quoc gia:" + countries.size());
        for (Country country : countries){
            System.out.println(country);
        }
    }
    public static List<Country> readCountries(String filePath){
        List<Country> countries = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while ((line = reader.readLine()) != null){
                if(line.isBlank() ){
                    continue;
                }
                Country country = parseLine(line);
                if(country != null){
                    countries.add(country);
                }
            }
        } catch (IOException e) {
            System.err.println("loi doc file: " + e.getMessage());
        }
        return countries;

    }
    private static Country parseLine(String line){
        String[] parts = line.split(",");
        if(parts.length != 3){
            System.err.println("Dinh dang khong hop le: " + line);
            return null;
        }
        try{
            int id = Integer.parseInt(removeQuotes(parts[0]));
            String code = removeQuotes(parts[1]);
            String name = removeQuotes(parts[2]);
            return new Country(id, name, code);
        } catch (NumberFormatException e){
            System.err.println("Loi chuyen doi id: " + line);
            return null;
        }
    }
    public static String removeQuotes(String value){
        return value.replace("\"", "").trim();
    }
}
