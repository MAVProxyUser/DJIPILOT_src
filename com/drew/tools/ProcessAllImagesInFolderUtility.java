package com.drew.tools;

import com.drew.imaging.FileTypeDetector;
import com.drew.imaging.jpeg.JpegProcessingException;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public class ProcessAllImagesInFolderUtility {
    static class BasicFileHandler extends FileHandlerBase {
        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Metadata metadata0, String s, PrintStream printStream0) {
        }
    }

    interface FileHandler {
        boolean Illllllllllllllllllllllllll(File arg1);

        void Illlllllllllllllllllllllllll(File arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File arg1, Metadata arg2, String arg3, PrintStream arg4);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File arg1, PrintStream arg2, String arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File arg1, Throwable arg2, PrintStream arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream arg1);
    }

    static abstract class FileHandlerBase implements FileHandler {
        private int hTA;
        private int hTB;
        private int hTC;
        private long hTD;
        private final Set hTz;

        protected String Illlllllllllllllllllllllll(File file0) {
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandler
        public boolean Illllllllllllllllllllllllll(File file0) {
            String s = this.Illlllllllllllllllllllllll(file0);
            return s != null && (this.hTz.contains(s.toLowerCase()));
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandler
        public void Illlllllllllllllllllllllllll(File file0) {
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandler
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Metadata metadata0, String s, PrintStream printStream0) {
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandler
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, PrintStream printStream0, String s) {
            ++this.hTA;
            this.hTD += file0.length();
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandler
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Throwable throwable0, PrintStream printStream0) {
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandler
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
        }
    }

    static class MarkdownTableOutputHandler extends FileHandlerBase {
        static class Row {
            final File file;
            final Metadata hTH;
            final String hTI;
            private String hTJ;
            private String hTK;
            private String manufacturer;
            private String model;
            private String thumbnail;

            Row(File file0, Metadata metadata0, String s) {
            }

            static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row processAllImagesInFolderUtility$MarkdownTableOutputHandler$Row0) {
            }

            static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row processAllImagesInFolderUtility$MarkdownTableOutputHandler$Row0) {
            }

            static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row processAllImagesInFolderUtility$MarkdownTableOutputHandler$Row0) {
            }

            static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row processAllImagesInFolderUtility$MarkdownTableOutputHandler$Row0) {
            }

            static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row processAllImagesInFolderUtility$MarkdownTableOutputHandler$Row0) {
            }
        }

        private final Map hTE;
        private final Map hTF;

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) throws IOException {

            class com.drew.tools.ProcessAllImagesInFolderUtility.MarkdownTableOutputHandler.1 implements Comparator {
                final MarkdownTableOutputHandler hTG;

                com.drew.tools.ProcessAllImagesInFolderUtility.MarkdownTableOutputHandler.1(MarkdownTableOutputHandler processAllImagesInFolderUtility$MarkdownTableOutputHandler0) {
                }

                public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row processAllImagesInFolderUtility$MarkdownTableOutputHandler$Row0, Row processAllImagesInFolderUtility$MarkdownTableOutputHandler$Row1) {
                }

                @Override
                public int compare(Object object0, Object object1) {
                }
            }

        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Metadata metadata0, String s, PrintStream printStream0) {
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
        }
    }

    static class TextFileOutputHandler extends FileHandlerBase {
        private static final String bnC;

        private static PrintWriter Illlllllllllllllllllllll(File file0) throws IOException {
            BufferedInputStream bufferedInputStream0;
            File file1 = new File(String.format("%s/metadata", file0.getParent()));
            if(!file1.exists()) {
                file1.mkdir();
            }
            OutputStreamWriter outputStreamWriter0 = new OutputStreamWriter(new FileOutputStream(String.format("%s/metadata/%s.txt", file0.getParent(), file0.getName())), "UTF-8");
            outputStreamWriter0.write("FILE: " + file0.getName() + "\n");
            try {
                bufferedInputStream0 = new BufferedInputStream(new FileInputStream(file0));
            }
            catch(Throwable throwable0) {
                bufferedInputStream0 = null;
                goto label_15;
            }
            try {
                outputStreamWriter0.write(String.format("TYPE: %s\n", FileTypeDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedInputStream0).toString().toUpperCase()));
                outputStreamWriter0.write("\n");
                goto label_18;
            }
            catch(Throwable throwable0) {
            }
        label_15:
            if(bufferedInputStream0 != null) {
                bufferedInputStream0.close();
            }
            throw throwable0;
        label_18:
            bufferedInputStream0.close();
            return new PrintWriter(outputStreamWriter0);
        }

        private static void Illllllllllllllllllllllll(File file0) {
            if(file0.isDirectory()) {
                if(file0.exists()) {
                    String[] arr_s = file0.list();
                    if(arr_s != null) {
                        for(int v = 0; v < arr_s.length; ++v) {
                            File file1 = new File(arr_s[v]);
                            if(file1.isDirectory()) {
                                TextFileOutputHandler.Illllllllllllllllllllllll(file1);
                            }
                            else {
                                file1.delete();
                            }
                        }
                    }
                }
                file0.delete();
                return;
            }
            throw new IllegalArgumentException("Must be a directory.");
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Illlllllllllllllllllllllllll(File file0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Metadata metadata0, PrintWriter printWriter0, Directory directory0, int v) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Writer writer0) throws IOException {
            if(writer0 != null) {
                writer0.write("Generated using metadata-extractor\n");
                writer0.write("https://drewnoakes.com/code/exif/\n");
                writer0.flush();
                writer0.close();
            }
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Metadata metadata0, String s, PrintStream printStream0) {
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, PrintStream printStream0, String s) {
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Throwable throwable0, PrintStream printStream0) {
        }
    }

    static class UnknownTagHandler extends FileHandlerBase {
        private HashMap hTL;

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Metadata metadata0, String s, PrintStream printStream0) {
        }

        @Override  // com.drew.tools.ProcessAllImagesInFolderUtility$FileHandlerBase
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {

            class com.drew.tools.ProcessAllImagesInFolderUtility.UnknownTagHandler.1 implements Comparator {
                final UnknownTagHandler hTM;

                com.drew.tools.ProcessAllImagesInFolderUtility.UnknownTagHandler.1(UnknownTagHandler processAllImagesInFolderUtility$UnknownTagHandler0) {
                }

                public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0, Map.Entry map$Entry1) {
                }

                @Override
                public int compare(Object object0, Object object1) {
                }
            }

        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, FileHandler processAllImagesInFolderUtility$FileHandler0, String s, PrintStream printStream0) {
    }

    private static void cnr() {
    }

    public static void main(String[] arr_s) throws IOException, JpegProcessingException {
    }
}

