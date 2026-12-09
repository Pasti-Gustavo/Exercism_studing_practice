public class LogLevels {
        public static String message(String log) {
            String[] message = log.split(":");
            return message[1].trim();
        }
    
        public static String logLevel(String log) {
            String [] error = log.split("]");
            return error[0].replace("[", "").trim().toLowerCase();
        }
    
        public static String reformat(String log) {
            return message(log).trim() + " (" + logLevel(log).trim().toLowerCase() + ")";
        }
}

