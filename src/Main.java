public class Main {

    public static Airplane boeing747(){
        return Airplane.builder()
                .type("Boeing 747")
                .length(70)
                .speed(933)
                .capacity(416)
                .range(13450)
                .build();
    }
    public static Airplane boeing787(){
        return Airplane.builder()
                .type("Boeing 787 Dreamliner")
                .length(62)
                .speed(913)
                .capacity(296)
                .range(13620)
                .build();
    }
    public static Airplane airbus380 (){
        return Airplane.builder()
                .type("Airbus A380")
                .length(73)
                .speed(945)
                .capacity(853)
                .range(15200)
                .build();
    }
    public static Airplane airbus320 (){
        return Airplane.builder()
                .type("Airbus A320")
                .length(38)
                .speed(828)
                .capacity(186)
                .range(6300)
                .build();
    }
    public static void main(String[] args) {
        System.out.println(boeing747());
        System.out.println(boeing787());
        System.out.println(airbus380());
        System.out.println(airbus320());
    }
}