import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// Clase abstracta Room: Representa una habitación genérica. Demuestra ABSTRACCIÓN y HERENCIA.
// Atributos encapsulados (ENCAPSULAMIENTO). Subclases heredarán y sobrescribirán métodos (POLIMORFISMO).
abstract class Room {
    // Atributo privado (encapsulamiento)
    private boolean visited = false;

    // Método abstracto: Debe implementarse en subclases (abstracción y polimorfismo)
    public abstract void enter(Player player, Scanner scanner);

    // Getter y Setter para visited (encapsulamiento)
    public boolean isVisited() {
        return visited;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }
}

// Subclase EntranceRoom: Herencia de Room. No tiene enigma.
class EntranceRoom extends Room {
    @Override
    public void enter(Player player, Scanner scanner) {
        System.out.println("Estás en la entrada de la mansión abandonada. ¡Comienza la aventura!");
        setVisited(true);
    }
}

// Subclase CandyRoom: Herencia de Room. Termina el juego.
class CandyRoom extends Room {
    @Override
    public void enter(Player player, Scanner scanner) {
        System.out.println("¡Has encontrado la habitación de los dulces! ¡Feliz Halloween!");
        player.setFoundCandy(true); // Marca el fin del juego
        setVisited(true);
    }
}

// Subclase NormalRoom: Herencia de Room. Contiene enigmas (COMPOSICIÓN: Tiene una lista de Enigma).
class NormalRoom extends Room {
    // Composición: Lista de enigmas como atributo
    private List<Enigma> enigmas;

    public NormalRoom(List<Enigma> enigmas) {
        this.enigmas = enigmas;
    }

    @Override
    public void enter(Player player, Scanner scanner) {
        if (!isVisited()) {
            System.out.println("Has entrado en una habitación embrujada. Resuelve el enigma para avanzar.");
            Random random = new Random();
            Enigma enigma = enigmas.get(random.nextInt(enigmas.size())); // Enigma aleatorio
            System.out.println(enigma.getQuestion());
            String answer = scanner.nextLine().trim().toLowerCase();

            while (!enigma.solve(answer)) {
                System.out.println("Incorrecto. Intenta de nuevo.");
                answer = scanner.nextLine().trim().toLowerCase();
            }
            System.out.println("¡Correcto! Puedes moverte.");
            setVisited(true);
        } else {
            System.out.println("Ya has visitado esta habitación.");
        }

        // Bonus: Fantasma con 10% de probabilidad
        if (Math.random() < 0.1) {
            System.out.println("¡Un fantasma aparece! Resuelve DOS enigmas para escapar.");
            for (int i = 0; i < 2; i++) {
                Enigma ghostEnigma = enigmas.get(new Random().nextInt(enigmas.size()));
                System.out.println(ghostEnigma.getQuestion());
                String ghostAnswer = scanner.nextLine().trim().toLowerCase();
                while (!ghostEnigma.solve(ghostAnswer)) {
                    System.out.println("Incorrecto. El fantasma se ríe. Intenta de nuevo.");
                    ghostAnswer = scanner.nextLine().trim().toLowerCase();
                }
                System.out.println("¡Enigma resuelto! El fantasma se debilita.");
            }
            System.out.println("¡El fantasma desaparece!");
        }
    }
}

// Clase Enigma: Representa un enigma simple. Encapsulamiento de pregunta y respuesta.
class Enigma {
    private String question;
    private String answer;

    public Enigma(String question, String answer) {
        this.question = question;
        this.answer = answer.toLowerCase();
    }

    // Getter (encapsulamiento)
    public String getQuestion() {
        return question;
    }

    // Método para resolver (lógica encapsulada)
    public boolean solve(String userAnswer) {
        return userAnswer.equals(answer);
    }
}

// Clase Position: Encapsula coordenadas (encapsulamiento).
class Position {
    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getters y Setters
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}

// Clase Player: Representa al jugador. Encapsulamiento de posición y estado.
class Player {
    private Position position;
    private boolean foundCandy = false;

    public Player(Position startPosition) {
        this.position = startPosition;
    }

    // Getters y Setters
    public Position getPosition() {
        return position;
    }

    public boolean hasFoundCandy() {
        return foundCandy;
    }

    public void setFoundCandy(boolean found) {
        this.foundCandy = found;
    }

    // Método para mover (lógica de movimiento)
    public void move(String direction, Mansion mansion, Scanner scanner) {
        int newX = position.getX();
        int newY = position.getY();

        switch (direction.toLowerCase()) {
            case "norte":
                newY--;
                break;
            case "sur":
                newY++;
                break;
            case "este":
                newX++;
                break;
            case "oeste":
                newX--;
                break;
            default:
                System.out.println("Dirección inválida.");
                return;
        }

        if (mansion.isValidPosition(newX, newY)) {
            position.setX(newX);
            position.setY(newY);
            System.out.println("Te has movido a: (" + newX + ", " + newY + ")");
        } else {
            System.out.println("No puedes ir por ahí. ¡Pared embrujada!");
        }
    }
}

// Clase Mansion: Composición con matriz de Room (COMPOSICIÓN). Gestiona la estructura.
class Mansion {
    private Room[][] grid = new Room[4][4];
    private Position entrancePosition;
    private Position candyPosition;
    private List<Enigma> allEnigmas; // Lista compartida de enigmas

    public Mansion(List<Enigma> enigmas) {
        this.allEnigmas = enigmas;
        initialize();
    }

    private void initialize() {
        Random random = new Random();
        // Asignar posiciones aleatorias para entrada y dulces
        int ex = random.nextInt(4);
        int ey = random.nextInt(4);
        int cx, cy;
        do {
            cx = random.nextInt(4);
            cy = random.nextInt(4);
        } while (cx == ex && cy == ey);

        entrancePosition = new Position(ex, ey);
        candyPosition = new Position(cx, cy);

        // Llenar la cuadrícula
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i == ex && j == ey) {
                    grid[i][j] = new EntranceRoom();
                } else if (i == cx && j == cy) {
                    grid[i][j] = new CandyRoom();
                } else {
                    grid[i][j] = new NormalRoom(allEnigmas); // Composición
                }
            }
        }
    }

    public Room getRoom(int x, int y) {
        return grid[x][y];
    }

    public Position getEntrancePosition() {
        return entrancePosition;
    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < 4 && y >= 0 && y < 4;
    }

    public List<String> getValidDirections(Position pos) {
        List<String> directions = new ArrayList<>();
        if (pos.getY() > 0) directions.add("norte");
        if (pos.getY() < 3) directions.add("sur");
        if (pos.getX() > 0) directions.add("oeste");
        if (pos.getX() < 3) directions.add("este");
        return directions;
    }

    public boolean isCandyRoom(int x, int y) {
        return x == candyPosition.getX() && y == candyPosition.getY();
    }
}

// Clase principal Game: Orquesta el juego. Crea objetos (instanciación).
public class HalloweenGame {
    public static void main(String[] args) {
        // Crear lista de enigmas (ejemplos simples, puedes agregar más)
        List<Enigma> enigmas = new ArrayList<>();
        enigmas.add(new Enigma("¿Qué animal negro trae mala suerte en Halloween?", "gato"));
        enigmas.add(new Enigma("¿Qué fruta se vacía y se ilumina desde dentro para ahuyentar a los espíritus errantes?", "Calabaza"));
        enigmas.add(new Enigma("¿Qué susurran los niños al cruzar un umbral la noche del 31 de octubre?", "Dulce o travesura"));
        enigmas.add(new Enigma("¿Qué se oculta bajo una sábana blanca para parecer un espectro?", "Fantasma"));
        enigmas.add(new Enigma("¿Qué ser inmortal duerme en un ataúd y huye de la luz del día?", "Vampiro"));
        enigmas.add(new Enigma("¿Qué dulce ofrenda se entrega para calmar a las sombras que llaman a la puerta?", "Dulces"));
        enigmas.add(new Enigma("¿Qué estructura de madera señala el camino hacia el reposo eterno?", "Tumba"));


        // Crear mansión con enigmas (composición)
        Mansion mansion = new Mansion(enigmas);

        // Crear jugador en posición de entrada
        Player player = new Player(mansion.getEntrancePosition());

        Scanner scanner = new Scanner(System.in);

        // Bucle principal del juego
        while (!player.hasFoundCandy()) {
            int x = player.getPosition().getX();
            int y = player.getPosition().getY();
            Room currentRoom = mansion.getRoom(x, y);
            currentRoom.enter(player, scanner); // Polimorfismo: Llama al método correcto según tipo de Room

            if (player.hasFoundCandy()) break; // Si es CandyRoom, termina

            // Mostrar y pedir dirección
            List<String> validDirs = mansion.getValidDirections(player.getPosition());
            System.out.println("¿A dónde quieres ir? Opciones: " + String.join(", ", validDirs));
            String direction = scanner.nextLine().trim().toLowerCase();

            if (validDirs.contains(direction)) {
                player.move(direction, mansion, scanner);
            } else {
                System.out.println("Dirección no válida. Intenta de nuevo.");
            }
        }

        scanner.close();
        System.out.println("Fin del juego. ¡Gracias por jugar!");
    }
}