import java.util.Scanner;

public class BigMonster extends Monster{

    private String image = "\uD83D\uDC79";

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    // переопредилим метод:
    @Override
    public boolean taskMonster(int difficultGame){
        System.out.println("Решите задачу:");
        if (difficultGame == 1){
            return taskMonster();
        }else if (difficultGame <= 3) {
            int x = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int y = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int z = r.nextInt(100 * (difficultGame - 1), 100 * difficultGame);
            int trueAnswer = x * y - z;
            System.out.println("Реши пример: " + x + " * " + y + " - " + z + " = ?");

            Scanner sc = new Scanner(System.in);
            long startTime = System.currentTimeMillis();
            int ans = sc.nextInt();
            long endTime = System.currentTimeMillis();

            long timeLimit = 10 * difficultGame; // 10, 20, 30 секунд в зависимости от сложности
            if ((endTime - startTime) > timeLimit * 1000) {
                System.out.println("Время вышло! Ты проиграл эту битву!");
                return false;
            }

            if (trueAnswer == ans) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            }
            System.out.println("Ты проиграл эту битву!");
            return false;
        } else {
            // Квадратные уравнения для сложности 4 и 5
            int a = r.nextInt(5) + 1; // от 1 до 5
            int b = r.nextInt(20) - 10; // от -10 до 9
            int c = r.nextInt(20) - 10; // от -10 до 9

            // Генерируем целые корни для простоты
            int root1 = r.nextInt(10) - 5; // от -5 до 4
            int root2 = r.nextInt(10) - 5; // от -5 до 4

            // Вычисляем коэффициенты по корням: (x - r1)(x - r2) = x^2 - (r1+r2)x + r1*r2
            a = 1;
            b = -(root1 + root2);
            c = root1 * root2;

            int discriminant = b * b - 4 * a * c;
            int expectedRoot1 = (int)((-b + Math.sqrt(discriminant)) / (2 * a));
            int expectedRoot2 = (int)((-b - Math.sqrt(discriminant)) / (2 * a));

            System.out.println("Реши квадратное уравнение: " + a + "x² + " + b + "x + " + c + " = 0");
            System.out.println("Введите первый корень (или 0 если нет корней):");

            Scanner sc = new Scanner(System.in);
            long startTime = System.currentTimeMillis();
            int ans1 = sc.nextInt();
            System.out.println("Введите второй корень:");
            int ans2 = sc.nextInt();
            long endTime = System.currentTimeMillis();

            long timeLimit = 30; // 30 секунд на квадратное уравнение
            if ((endTime - startTime) > timeLimit * 1000) {
                System.out.println("Время вышло! Ты проиграл эту битву!");
                return false;
            }

            if ((ans1 == expectedRoot1 && ans2 == expectedRoot2) || (ans1 == expectedRoot2 && ans2 == expectedRoot1)) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            }
            System.out.println("Ты проиграл эту битву! Правильные корни: " + expectedRoot1 + " и " + expectedRoot2);
            return false;
        }
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}