//package com.dpc.mission_service.util;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import java.io.File;
//import java.io.IOException;
//import java.util.List;
//import java.util.Map;
//
//public class PythonScriptExecutor {
//    private static final ObjectMapper objectMapper = new ObjectMapper();
//
//    public static Map<String, Object> executeMatchingScript(Map<String, Object> cvData, List<Map<String, Object>> missions) throws IOException, InterruptedException {
//        File cvFile = File.createTempFile("cv_data", ".json");
//        File missionsFile = File.createTempFile("missions_data", ".json");
//        File outputFile = File.createTempFile("matching_output", ".json");
//
//        objectMapper.writeValue(cvFile, cvData);
//        objectMapper.writeValue(missionsFile, missions);
//
//        String pythonScriptPath = "/app/scripts/profile_mission_matcher.py"; // Update with actual path
//        ProcessBuilder pb = new ProcessBuilder(
//                "python3", pythonScriptPath,
//                cvFile.getAbsolutePath(),
//                missionsFile.getAbsolutePath(),
//                outputFile.getAbsolutePath()
//        );
//
//        Process process = pb.start();
//        int exitCode = process.waitFor();
//        if (exitCode != 0) {
//            throw new RuntimeException("Python script execution failed with exit code: " + exitCode);
//        }
//
//        Map<String, Object> result = objectMapper.readValue(outputFile, Map.class);
//
//        cvFile.delete();
//        missionsFile.delete();
//        outputFile.delete();
//
//        return result;
//    }
//}
