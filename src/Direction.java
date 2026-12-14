public enum Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST;

    public static Direction stringToEnum(String s) {
        return switch (s) {
            case "N" -> Direction.NORTH;
            case "S" -> Direction.SOUTH;
            case "E" -> Direction.EAST;
            case "W" -> Direction.WEST;
            default -> null;
        };
    }
}
