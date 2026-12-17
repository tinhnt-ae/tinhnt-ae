public class LogLevels {

    static String ERROR = "\\[ERROR\\]";
    static String WARNING = "\\[WARNING\\]";
    static String INFO = "\\[INFO\\]";
    
    public static String message(String logLine) {
        return logLine.replaceAll(":", "").replaceAll(ERROR,"").replaceAll(WARNING, "").replaceAll(INFO, "").trim();
    }

    public static String logLevel(String logLine) {
        int start = logLine.indexOf("[");
        int end = logLine.indexOf("]");
        return logLine.substring(start + 1, end).toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine).concat(" ").concat("(").concat(logLevel(logLine)).concat(")");
    }
}
