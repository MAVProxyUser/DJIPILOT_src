package dji.internal.util;

import android.content.Context;
import android.text.TextUtils;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class FileUtils {
    public static final Observer EMPTY_OBSERVER;

    static {
    }

    static List access$000(String s, String s1) {
    }

    private static String convertStreamToString(InputStream inputStream0) throws IOException {
    }

    public static void copyFile(File file0, File file1) {

        final class dji.internal.util.FileUtils.4 implements OnSubscribe {
            final File val$dst;
            final File val$src;

            dji.internal.util.FileUtils.4(File file0, File file1) {
                this.val$src = file0;
                this.val$dst = file1;
                super();
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static boolean createDirectoryIfNeededAtPath(String s) {
    }

    public static Observable createFileAtPath(String s, String s1, Boolean boolean0) {

        final class dji.internal.util.FileUtils.3 implements Func1 {
            final String val$fileContent;
            final String val$filePath;
            final Boolean val$shouldAppend;

            dji.internal.util.FileUtils.3(Boolean boolean0, String s, String s1) {
            }

            public Observable call(Boolean boolean0) {
                Boolean boolean1 = Boolean.valueOf(false);
                if(boolean0.booleanValue()) {
                    try {
                        if(this.val$shouldAppend.booleanValue()) {
                            BufferedWriter bufferedWriter0 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.val$filePath, true), "UTF-8"));
                            bufferedWriter0.write(this.val$fileContent);
                            bufferedWriter0.flush();
                            bufferedWriter0.close();
                            return Observable.just(Boolean.valueOf(true));
                        }
                        FileWriter fileWriter0 = new FileWriter(this.val$filePath, false);
                        fileWriter0.write(this.val$fileContent);
                        fileWriter0.flush();
                        fileWriter0.close();
                        return Observable.just(Boolean.valueOf(true));
                    }
                    catch(IOException unused_ex) {
                        return Observable.just(boolean1);
                    }
                }
                return Observable.just(boolean1);
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public static Observable createFileIfNeededAtPath(String s) {

        final class dji.internal.util.FileUtils.2 implements OnSubscribe {
            final String val$filePath;

            dji.internal.util.FileUtils.2(String s) {
                this.val$filePath = s;
                super();
            }

            public void call(Subscriber subscriber0) {
                boolean z;
                File file0 = new File(this.val$filePath);
                if(file0.exists()) {
                    z = true;
                }
                else if(file0.isDirectory()) {
                    z = false;
                }
                else {
                    FileUtils.createDirectoryIfNeededAtPath(file0.getParent());
                    try {
                        z = file0.createNewFile();
                    }
                    catch(IOException unused_ex) {
                        if(subscriber0.isUnsubscribed()) {
                            return;
                        }
                        z = false;
                    }
                }
                if(subscriber0.isUnsubscribed()) {
                    return;
                }
                subscriber0.onNext(Boolean.valueOf(z));
                subscriber0.onCompleted();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static Observable createZipFromFiles(String s, List list0, boolean z) {

        final class dji.internal.util.FileUtils.7 implements OnSubscribe {
            final List val$fileList;
            final boolean val$shouldDeleteOriginal;
            final String val$zipDestinationPath;

            dji.internal.util.FileUtils.7(String s, List list0, boolean z) {
                this.val$zipDestinationPath = s;
                this.val$fileList = list0;
                this.val$shouldDeleteOriginal = z;
                super();
            }

            public void call(Subscriber subscriber0) {
                try {
                    ZipOutputStream zipOutputStream0 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(this.val$zipDestinationPath)));
                    byte[] arr_b = new byte[0x800];
                    for(Object object0: this.val$fileList) {
                        File file0 = (File)object0;
                        BufferedInputStream bufferedInputStream0 = new BufferedInputStream(new FileInputStream(file0), 0x800);
                        zipOutputStream0.putNextEntry(new ZipEntry(file0.getName()));
                        while(true) {
                            int v = bufferedInputStream0.read(arr_b, 0, 0x800);
                            if(v == -1) {
                                break;
                            }
                            zipOutputStream0.write(arr_b, 0, v);
                        }
                        bufferedInputStream0.close();
                        if(!this.val$shouldDeleteOriginal) {
                            continue;
                        }
                        FileUtils.deleteFile(file0);
                    }
                    zipOutputStream0.close();
                }
                catch(Exception unused_ex) {
                    if(!subscriber0.isUnsubscribed()) {
                        subscriber0.onError(null);
                    }
                }
                if(!subscriber0.isUnsubscribed()) {
                    subscriber0.onNext(Boolean.valueOf(true));
                    subscriber0.onCompleted();
                }
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static boolean deleteFile(File file0) {
        return file0.delete();
    }

    public static boolean directoryPathHasFile(String s) {
        File[] arr_file = new File(s).listFiles();
        return arr_file != null && arr_file.length != 0;
    }

    public static boolean fileExistsAtPath(String s) {
    }

    public static Observable getAllFilesAtPath(String s, String s1) {
        return Observable.create(new OnSubscribe(new File(s), s1) {
            final String val$fileExtention;
            final File val$parentDir;

            public void call(Subscriber subscriber0) {
                ArrayList arrayList0 = new ArrayList();
                if(this.val$parentDir.exists()) {
                    File[] arr_file = this.val$parentDir.listFiles();
                    if(arr_file != null && arr_file.length > 0) {
                        for(int v = 0; v < arr_file.length; ++v) {
                            File file0 = arr_file[v];
                            if(file0.isDirectory()) {
                                arrayList0.addAll(FileUtils.access$000(file0.getPath(), this.val$fileExtention));
                            }
                            else if(TextUtils.isEmpty(this.val$fileExtention)) {
                                arrayList0.add(file0);
                            }
                            else if(file0.getName().endsWith(this.val$fileExtention)) {
                                arrayList0.add(file0);
                            }
                        }
                    }
                }
                else {
                    if(subscriber0.isUnsubscribed()) {
                        return;
                    }
                    subscriber0.onError(null);
                }
                if(subscriber0.isUnsubscribed()) {
                    return;
                }
                subscriber0.onNext(arrayList0);
                subscriber0.onCompleted();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Subscriber)object0));
            }
        }).subscribeOn(Schedulers.trampoline());
    }

    private static List getAllFilesAtPathNoRecursive(String s, String s1) {
    }

    public static Observable getAllZipFilesAtPath(String s) {
    }

    public static File getLatestFilefromDir(String s) {
    }

    public static String getMD5HashValueOfAFile(String s) throws NoSuchAlgorithmException, IOException {
    }

    public static byte[] getMD5HashValueOfAFile(Context context0, String s) {
    }

    public static String getSHA1HashValueOfAFile(String s) throws NoSuchAlgorithmException, IOException {
    }

    public static String getStringFromFile(String s) throws IOException {
    }

    public static boolean isDirectory(String s) {
    }

    public static void moveFile(File file0, File file1) {
    }

    public static byte[] readFile(Context context0, String s) {
    }

    public static void removeFilesAtPath(String s) {

        final class dji.internal.util.FileUtils.5 implements Func1 {
            public Observable call(File file0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public static void writeBytesToFile(Context context0, String s, byte[] arr_b) {
    }

    public static void writeStringToFile(String s, String s1, boolean z) throws IOException {
    }

    final class dji.internal.util.FileUtils.1 implements Observer {
        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Boolean boolean0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }
    }

}

