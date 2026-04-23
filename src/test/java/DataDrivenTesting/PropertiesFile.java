package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class PropertiesFile {
    public static void main(String args[]) throws IOException {
        Properties objprop = new Properties();
        FileInputStream fs = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\application.properties");
        objprop.load(fs);

        String url = objprop.getProperty("applicationUrl");
        String uid = objprop.getProperty("userid");
        String pwd = objprop.getProperty("password");
        System.out.println(url+"\t"+uid+"\t"+pwd);

        //reading keys
        //1)
        System.out.println(objprop.keySet());
        //2)
        Set<String> allKeys = objprop.stringPropertyNames();
        for (String k:allKeys){
            System.out.println(k);
        }

        //reading values
        System.out.println(objprop.values());
    }
}
