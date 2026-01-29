package edu.supmti.hadoop;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) {
        
        if (args.length < 1) {
            System.out.println("Usage: hadoop jar <jar> <fichier_a_lire>");
            System.exit(1);
        }

        String targetFile = args[0];
        Configuration conf = new Configuration();

        try {
            FileSystem fs = FileSystem.get(conf);
            Path path = new Path(targetFile);

            if (!fs.exists(path)) {
                System.out.println("Erreur : Le fichier " + targetFile + " n'existe pas.");
                System.exit(1);
            }

            FSDataInputStream inStream = fs.open(path);
            BufferedReader br = new BufferedReader(new InputStreamReader(inStream));
            String line;

            System.out.println("--- DÉBUT DU FICHIER ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("--- FIN DU FICHIER ---");

            br.close();
            inStream.close();
            fs.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}