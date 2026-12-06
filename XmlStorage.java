

import java.io.File;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class XmlStorage {

    private static final String FILE_NAME = "bibleplanner.xml";

    // Load notes and prayers from XML
    public static void loadData(List<String> notes, List<String> prayers) {

        try {
            File file = new File(FILE_NAME);

            // If the XML file does not exist, create an empty one
            if (!file.exists()) {
                saveData(notes, prayers);
                return;
            }

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();

            Document document = builder.parse(file);

            document.getDocumentElement().normalize();

            // Load notes
            NodeList noteList = document.getElementsByTagName("note");

            for (int i = 0; i < noteList.getLength(); i++) {
                notes.add(noteList.item(i).getTextContent());
            }

            // Load prayers
            NodeList prayerList =
                    document.getElementsByTagName("prayer");

            for (int i = 0; i < prayerList.getLength(); i++) {
                prayers.add(prayerList.item(i).getTextContent());
            }

        } catch (Exception e) {
            System.out.println("Error loading XML data: " + e.getMessage());
        }
    }

    // Save notes and prayers to XML
    public static void saveData(List<String> notes, List<String> prayers) {

        try {
            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();

            Document document = builder.newDocument();

            // Create root element
            Element root = document.createElement("biblePlanner");
            document.appendChild(root);

            // Create notes section
            Element notesElement = document.createElement("notes");
            root.appendChild(notesElement);

            for (String note : notes) {
                Element noteElement = document.createElement("note");
                noteElement.setTextContent(note);
                notesElement.appendChild(noteElement);
            }

            // Create prayers section
            Element prayersElement = document.createElement("prayers");
            root.appendChild(prayersElement);

            for (String prayer : prayers) {
                Element prayerElement =
                        document.createElement("prayer");

                prayerElement.setTextContent(prayer);
                prayersElement.appendChild(prayerElement);
            }

            // Write XML document to file
            TransformerFactory transformerFactory =
                    TransformerFactory.newInstance();

            Transformer transformer =
                    transformerFactory.newTransformer();

            transformer.setOutputProperty(
                    javax.xml.transform.OutputKeys.INDENT, "yes");

            DOMSource source = new DOMSource(document);

            StreamResult result =
                    new StreamResult(new File(FILE_NAME));

            transformer.transform(source, result);

        } catch (Exception e) {
            System.out.println("Error saving XML data: " + e.getMessage());
        }
    }
}