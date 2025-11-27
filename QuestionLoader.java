// ================================================================
// FILE 6: QuestionLoader.java (Loads from JSON)
// ================================================================
import java.io.*;
import java.util.*;

public class QuestionLoader {

    // Loads questions from JSON file
    public static Map<String, List<Question>> loadFromFile(String filename) {
        Map<String, List<Question>> questionMap = new HashMap<>();
        questionMap.put("MCQ", new ArrayList<>());
        questionMap.put("TrueFalse", new ArrayList<>());
        questionMap.put("FillInBlank", new ArrayList<>());

        try {
            File file = new File(filename);
            if (!file.exists()) {
                System.out.println("⚠️  JSON file not found!");
                System.out.println("Please ensure 'questions.json' is in the project folder.");
                return questionMap;
            }

            BufferedReader reader = new BufferedReader(new FileReader(filename));
            StringBuilder jsonContent = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                jsonContent.append(line.trim());
            }
            reader.close();

            // Parse JSON
            parseJSON(jsonContent.toString(), questionMap);

            System.out.println("\n✅ Questions loaded successfully!");
//            System.out.println("   MCQ: " + questionMap.get("MCQ").size() + " questions");
//            System.out.println("   True/False: " + questionMap.get("TrueFalse").size() + " questions");
//            System.out.println("   Fill in Blank: " + questionMap.get("FillInBlank").size() + " questions");

        } catch (IOException e) {
            System.out.println("❌ Error loading questions: " + e.getMessage());
        }

        return questionMap;
    }

    // Improved JSON parser
    private static void parseJSON(String json, Map<String, List<Question>> questionMap) {
        try {
            // Extract questions array
            int start = json.indexOf("[");
            int end = json.lastIndexOf("]");
            if (start == -1 || end == -1) {
                System.out.println("⚠️  Invalid JSON format - no array found");
                return;
            }

            String questionsArray = json.substring(start + 1, end);

            // Split by question objects
            List<String> questionStrings = new ArrayList<>();
            int braceCount = 0;
            StringBuilder current = new StringBuilder();

            for (char c : questionsArray.toCharArray()) {
                if (c == '{') braceCount++;
                if (c == '}') braceCount--;

                current.append(c);

                if (braceCount == 0 && current.length() > 0) {
                    String qStr = current.toString().trim();
                    if (qStr.startsWith("{") && qStr.endsWith("}")) {
                        questionStrings.add(qStr);
                    }
                    current = new StringBuilder();
                }
            }

            // Parse each question
            for (String qStr : questionStrings) {
                Map<String, String> fields = extractFields(qStr);

                String type = fields.get("type");
                String questionText = fields.get("question");
                String answer = fields.get("answer");

                if (type != null && questionText != null && answer != null) {

                    if (type.equals("MCQ")) {
                        Question question = QuestionFactory.createMCQ(
                                questionText,
                                fields.get("optionA"),
                                fields.get("optionB"),
                                fields.get("optionC"),
                                fields.get("optionD"),
                                answer
                        );
                        questionMap.get("MCQ").add(question);

                    } else if (type.equals("TrueFalse")) {
                        Question question = QuestionFactory.createTrueFalse(questionText, answer);
                        questionMap.get("TrueFalse").add(question);

                    } else if (type.equals("FillInBlank")) {
                        Question question = QuestionFactory.createFillInBlank(questionText, answer);
                        questionMap.get("FillInBlank").add(question);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("⚠️  Error parsing JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Extract key-value pairs from JSON object string
    private static Map<String, String> extractFields(String jsonObject) {
        Map<String, String> fields = new HashMap<>();

        // Remove outer braces
        jsonObject = jsonObject.trim();
        if (jsonObject.startsWith("{")) jsonObject = jsonObject.substring(1);
        if (jsonObject.endsWith("}")) jsonObject = jsonObject.substring(0, jsonObject.length() - 1);

        // Split by comma, but not inside quotes
        List<String> pairs = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (char c : jsonObject.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            }
            if (c == ',' && !inQuotes) {
                pairs.add(current.toString().trim());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        if (current.length() > 0) {
            pairs.add(current.toString().trim());
        }

        // Extract key-value from each pair
        for (String pair : pairs) {
            int colonIndex = pair.indexOf(":");
            if (colonIndex > 0) {
                String key = pair.substring(0, colonIndex).trim().replace("\"", "");
                String value = pair.substring(colonIndex + 1).trim().replace("\"", "");
                fields.put(key, value);
            }
        }

        return fields;
    }
}


