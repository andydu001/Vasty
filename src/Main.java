
/*
This program copy the contents from one file to another,vice_versa.
It transfers data copied from the keyboard to the files.

 */

import java.awt.*;
import java.awt.datatransfer.*;
import java.io.IOException;
import java.nio.file.*;
public class Main {
    public static void main(String[] args) throws IOException, UnsupportedFlavorException {

        //get the Toolkit instance
        Toolkit tools =  Toolkit.getDefaultToolkit();
        //get the Clipboard instance
        Clipboard clipboard = tools.getSystemClipboard();
        //get the keyboard contents
        Object ob  =  clipboard.getData(DataFlavor.stringFlavor);

        Path path = Paths.get( "C:\\Users\\andyd\\OneDrive\\Documents\\MADA.txt");

        String str = (String) ob;

        if (!path.toFile().exists()) {

            Files.createFile(path);

        } else if (path.toFile().exists()) {

            System.out.println("The path " + path.toString() + " does exist.");

            //write the keyboard contents to the files
            Files.writeString(path, str, StandardOpenOption.WRITE);

            System.out.println(Files.readString(path));

            Path path2 = Paths.get("C:\\Users\\andyd\\OneDrive\\Documents\\CAD.txt");
            //copy the files contents
            Files.copy(path, path2, StandardCopyOption.REPLACE_EXISTING);

        } else {

            System.out.println("The path " + path.toString() + " does exist.");

        }

    }
}