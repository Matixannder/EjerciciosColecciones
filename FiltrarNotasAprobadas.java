import java.util.List;

public class FiltrarNotasAprobadas {
    public static void main(String[] args) {
        var scoresList = List.of(3.4, 4.1, 3.2, 5.5, 6.1, 4.0, 3.9, 1.5, 2.0, 7.0, 7.0);

        System.out.printf("Las notas son: %s\n", scoresList.toString());

        System.out.println("Y las aprobadas: " + 
                scoresList.stream()
                .filter(score -> score >= 4)
                .toList()
                .toString()
                );
    }
}
