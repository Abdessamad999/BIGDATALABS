package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {

    public static void main(String[] args) throws IOException {

        if (args.length != 2) {
            System.out.println("Usage: WriteHDFS <hdfs_path> <text_to_write>");
            System.exit(1);
        }

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path filepath = new Path(args[0]);

        if (fs.exists(filepath)) {
            System.out.println("File already exists on HDFS: " + filepath);
            fs.close();
            System.exit(1);
        }

        FSDataOutputStream outStream = fs.create(filepath);
        outStream.writeUTF(args[1]);
        outStream.close();

        System.out.println("File created successfully: " + filepath);

        fs.close();
    }
}
