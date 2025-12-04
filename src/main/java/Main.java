public class Main {
    public static long toMilesPerHour (double kilometresPerHour) {
        if (kilometresPerHour < 0) return -1;
        return Math.round(kilometresPerHour / 1.609);
    }
    public static void main() {
        System.out.println(toMilesPerHour(1.5)); // 1
        System.out.println(toMilesPerHour(10.25)); // 6
        System.out.println(toMilesPerHour(-5.6)); // -1
        System.out.println(toMilesPerHour(25.42)); // 16
        System.out.println(toMilesPerHour(75.114)); // 47
    }
}
// too ez