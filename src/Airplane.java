public class Airplane {
    private final String type;
    private final int length;
    private final int speed;
    private final int capacity;
    private final int range;


    public String toString(){
        return "Airplane " + type + ":length " +
                length + "m," + "speed: " + speed +
                "km/h, " + "capacity " + capacity +
                " passengers, " + "range " + range + "km";
    }
    public Airplane(String type, int length, int speed, int capacity, int range) {
        this.type = type;
        this.length = length;
        this.speed = speed;
        this.capacity = capacity;
        this.range = range;
    }

    public static AirplaneBuilder builder() {
        return new AirplaneBuilder();
    }

    public static class AirplaneBuilder {
        private String type;
        private int length;
        private int speed;
        private int capacity;
        private int range;

        public AirplaneBuilder type(String type) {
            this.type = type;
            return this;
        }

        public AirplaneBuilder length(int length) {
            this.length = length;
            return this;
        }

        public AirplaneBuilder speed(int speed) {
            this.speed = speed;
            return this;
        }

        public AirplaneBuilder capacity(int capacity) {
            this.capacity = capacity;
            return this;
        }

        public AirplaneBuilder range(int range) {
            this.range = range;
            return this;
        }

        public Airplane build() {
            return new Airplane(type, length, speed, capacity, range);
        }
    }
}