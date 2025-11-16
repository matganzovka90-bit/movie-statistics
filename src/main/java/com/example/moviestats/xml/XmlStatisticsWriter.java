package com.example.moviestats.xml;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.Map;

public class XmlStatisticsWriter {

    private static final String OUTPUT_DIR = "src/main/resources/statistics/";
    public static void writeStatistics(Map<String, Integer> map, String attribute) {
        try {
            String nameXml = "statistics_by_" + attribute + ".xml";
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();

            Document document  = db.newDocument();
            Element rootElement = document.createElement("statistics");
            document.appendChild(rootElement);

            for(Map.Entry<String, Integer> entry : map.entrySet()) {
                Element item =  document.createElement("item");

                Element value = document.createElement("value");
                value.appendChild(document.createTextNode(entry.getKey()));

                Element count =  document.createElement("count");
                count.appendChild(document.createTextNode(String.valueOf(entry.getValue())));

                item.appendChild(value);
                item.appendChild(count);
                rootElement.appendChild(item);
            }

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(new File(OUTPUT_DIR + nameXml));

            transformer.transform(source, result);
            System.out.println("XML успішно створено!!!");

        } catch (ParserConfigurationException | TransformerException e) {
            throw new RuntimeException("Помилка під час створення XML-документа", e);
        }
    }
}
