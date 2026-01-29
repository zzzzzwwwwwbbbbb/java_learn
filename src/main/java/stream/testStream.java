package stream;

import java.io.*;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

public class testStream {
    public static final int limit = 100 * 1024;


    public static void spiltFile(File srcfile, File destdir) throws IOException {
        if (!srcfile.exists()||srcfile.length() ==0 || srcfile.isDirectory()){
            System.out.println("源文件不存在或为空或为目录");
            return;
        }

        if (!destdir.exists()){
            boolean mkdir = destdir.mkdirs();
            if (!mkdir){
                System.out.println("权限不足");
                return;
            }
        }

        String filename = srcfile.getName();
        long filetotalsize = srcfile.length();
        System.out.println("分割开始，源文件名"+filename+"源文件大小"+filetotalsize);
        try (FileInputStream fileInputStream = new FileInputStream(srcfile)){
            byte buffer[] = new byte[limit];
            int readlen;
            int partnum = 0;
            while ((readlen = fileInputStream.read(buffer))!=-1){
                File partfile = new File(destdir,filename+"-"+partnum);
                try (FileOutputStream fileOutputStream = new FileOutputStream(partfile)){
                    fileOutputStream.write(buffer,0,readlen);
                    fileOutputStream.flush();
                }
                System.out.println("输出子文件"+partfile.getAbsolutePath()+"文件大小为"+readlen+"字节");
                partnum++;
            }

        }
    }

    public static void combine(File srcdir, File destfile) throws IOException {
        if (!srcdir.exists() && !srcdir.isDirectory()) {
            System.out.println("分片文件目录不存在或者不是目录");
            return;
        }
        File Parentdir = destfile.getParentFile();
        if (!Parentdir.exists()) {
            Parentdir.mkdirs();
        }
        if (destfile.exists()) {
            destfile.delete();
        }
        String partname = getsourceFilename(srcdir);
        if (partname == null){
            System.out.println("【错误】未找到任何分片文件！");
        }
        File partfiles[] = srcdir.listFiles((dir, name) -> name.startsWith(partname+"-"));
        if (partfiles.length == 0 && partfiles == null) {
            System.out.println("分片目录下无有效分片文件");
            return;
        }
        Arrays.sort(partfiles, Comparator.comparingInt(f ->{
            String filename = f.getName();
            int numstart = filename.lastIndexOf("-")+1;
            return Integer.parseInt(filename.substring(numstart));
        }));
        int totalreadlen = 0;
        System.out.println("【合并开始】共找到 " + partfiles.length + " 个分片文件，开始合并...");
        try (FileOutputStream fileOutputStream = new FileOutputStream(destfile)){
            byte buffer[] = new byte[limit];
            int readlen;
            for (File partfile: partfiles) {
                try (FileInputStream fileInputStream = new FileInputStream(partfile)){
                    while ((readlen = fileInputStream.read(buffer)) !=-1){
                        fileOutputStream.write(buffer,0,readlen);
                        totalreadlen +=readlen;
                    }
                }
            }
            fileOutputStream.flush();
        }
        System.out.println("合成后的文件"+destfile.getAbsolutePath());
        System.out.println("合成后的文件总大小"+totalreadlen+"字节");
        }
        public static String getsourceFilename(File dir){
        File files[] = dir.listFiles((d,name)->name.contains("-"));
        if (files == null ||files.length == 0){
            return null;
        }
        String filename = files[0].getName();
        int lastdash = filename.lastIndexOf("-");
        return filename.substring(0,lastdash);
    }

    public static void main(String[] args)throws IOException {
        File file = new File("d:/1.jpeg");
        spiltFile(file, new File("d:/spilt"));
        File combineFile = new File("d:/spilt/combine_dir/combine.jpeg");
        combine(new File("d:/spilt"),combineFile);
    }
    }
