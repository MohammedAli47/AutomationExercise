package com.automationexcercise.utils;

import java.io.File;

public class FileUtils {
    private FileUtils() {
        // Private constructor to prevent instantiation
    }

    public static File getLastFileInFolder(File folder) {
        if (folder == null || !folder.exists() || !folder.isDirectory()) {
            LogUtils.error("Invalid directory path: " + folder);
            return null;
        }
        File[] files = folder.listFiles();
        if (files != null && files.length > 0) {
            File lastFile = files[files.length - 1];
            LogUtils.info("Last file in directory: " + lastFile.getAbsolutePath());
            return lastFile;
        } else {
            LogUtils.warn("No files found in directory: " + folder);
            return null;
        }
    }

    public static void deleteFiles(String pathToFolder) {
        File folder = new File(pathToFolder);
        if (!folder.exists() || !folder.isDirectory()) {
            LogUtils.error("Invalid directory path: " + folder);
            return;
        }
        File[] files = folder.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    if (file.delete()) {
                        LogUtils.info("Deleted file: " + file.getAbsolutePath());
                    } else {
                        LogUtils.error("Failed to delete file: " + file.getAbsolutePath());
                    }
                } else if (file.isDirectory()) {
                    deleteFiles(file.getPath()); // Recursively delete files in subdirectory
                    if (file.delete()) {
                        LogUtils.info("Deleted directory: " + file.getAbsolutePath());
                    } else {
                        LogUtils.error("Failed to delete directory: " + file.getAbsolutePath());
                    }
                }
            }
        } else {
            LogUtils.warn("No files found in directory: " + folder);
        }
    }
}
