public class BoatMovementsAllPass {
    public static boolean canTravelTo(boolean[][] map, int r1, int c1, int r2, int c2) {
        if (r1 < 0 || r1 >= map.length || c1 < 0 || c1 >= map[0].length ||
                r2 < 0 || r2 >= map.length || c2 < 0 || c2 >= map[0].length) return false;
        if (r1 == r2 && c2 - c1 == 2) return map[r1][c1] && map[r1][c1 + 1] && map[r2][c2];
        if ((Math.abs(r2 - r1) == 1 && c1 == c2) || (r1 == r2 && Math.abs(c2 - c1) == 1))
            return map[r1][c1] && map[r2][c2];
        return false;
    }


    public static void main(String[] args) {
        boolean[][] gameMatrix = {
                {false, true,  true,  false, false, false},
                {true,  true,  true,  false, false, false},
                {true,  true,  true,  true,  true,  true},
                {false, true,  true,  false, true,  true},
                {false, true,  true,  true,  false, true},
                {false, false, false, false, false, false},
        };

        System.out.println(canTravelTo(gameMatrix, 3, 2, 2, 2)); // true, Valid move
        System.out.println(canTravelTo(gameMatrix, 3, 2, 3, 4)); // false, Can't travel through land
        System.out.println(canTravelTo(gameMatrix, 3, 2, 5, 2)); // false, Out of bounds
    }
}
