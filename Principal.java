public class Principal {
    public static void main(String[] args) {

        Anime anime1 = new Anime("Naruto", "Accion", 220);
        Anime anime2 = new Anime("One Piece", "Aventura", 1000);

        Televisor tv1 = new Televisor("Samsung", 1080, "LED");
        Televisor tv2 = new Televisor("LG", 4, "OLED");

        Instrumento inst1 = new Instrumento("Guitarra", "Madera", "Cuerda");
        Instrumento inst2 = new Instrumento("Flauta", "Metal", "Aire");

        System.out.println(anime1);
        System.out.println(anime2);

        System.out.println(tv1);
        System.out.println(tv2);

        System.out.println(inst1);
        System.out.println(inst2);
    }
}