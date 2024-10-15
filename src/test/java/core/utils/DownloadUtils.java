package core.utils;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.file.*;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

public class DownloadUtils {
    public static void downloadFile(String storageFolder, String fileName, String url) throws IOException{
        BufferedInputStream in = null;
        FileOutputStream fileOut = null;

        try { in = new BufferedInputStream(new URL(url).openStream());
            File folder = new File(storageFolder);
            folder.mkdirs();
            fileOut = new FileOutputStream(storageFolder+fileName);
            byte[] data = new byte[1024];
            int count;
            while ((count = in .read(data, 0, 1024)) != -1) {
                fileOut.write(data, 0, count);
            }
        } finally {
            if ( in != null)
                in .close();
            if (fileOut != null)
                fileOut.close();
        }
    }

    public static void moveFile(String srcPath, String targetPath, String fileName) {
        File targetFolder = new File(targetPath);
        if (!targetFolder.exists()) {
            targetFolder.mkdirs();
        }
        Path result = null;
        try {
            result = Files.move(Paths.get(srcPath+fileName), Paths.get(targetPath+fileName),REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println("Exception while moving file: " + e);
        }
        if(result == null) {
            System.out.println(fileName+" File movement failed.");
        }
    }
}
