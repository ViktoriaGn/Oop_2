import java.io.File;
import java.util.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;

public class XMLReader {

    public static List<Address> readXML(String path) throws Exception {

        List<Address> list = new ArrayList<>();

        File file = new File(path);

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        Document doc = builder.parse(file);

        NodeList nodes = doc.getElementsByTagName("item");

        for (int i = 0; i < nodes.getLength(); i++) {

            Element element = (Element) nodes.item(i);

            Address address = new Address(
                    element.getAttribute("city"),
                    element.getAttribute("street"),
                    element.getAttribute("house"),
                    Integer.parseInt(element.getAttribute("floor"))
            );

            list.add(address);
        }

        return list;
    }
}