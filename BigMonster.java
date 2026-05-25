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

    @Override
    public boolean taskMonster(int difficultGame){
        System.out.println("⚔️ БОСС АТАКУЕТ! ⚔️");

        if (difficultGame == 1){
            return taskMonster();
        }

        if (difficultGame == 2 || difficultGame == 3) {
            // Примеры с умножением и вычитанием
            int x = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int y = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int z = r.nextInt(100 * (difficultGame - 1), 100 * difficultGame);
            int trueAnswer = x * y - z;
            System.out.println("Реши пример: " + x + " * " + y + " - " + z + " = ?");
            System.out.println("⏱️ У тебя " + (10 * difficultGame) + " секунд!");

            Scanner sc = new Scanner(System.in);
            long startTime = System.currentTimeMillis();

            // Используем отдельный поток для таймера
            Thread timerThread = new Thread(() -> {
                try {
                    for (int i = 0; i < 10 * difficultGame; i++) {
                        Thread.sleep(1000);
                        System.out.print(".");
                    }
                } catch (InterruptedException e) {
                    // Таймер прерван - пользователь ввел ответ
                }
            });
            timerThread.start();

            int ans = sc.nextInt();
            timerThread.interrupt();
            long endTime = System.currentTimeMillis();

            long timeLimit = 10 * difficultGame * 1000;
            if ((endTime - startTime) > timeLimit) {
                System.out.println("\n⏰ Время вышло! Ты проиграл эту битву!");
                return false;
            }

            if (trueAnswer == ans) {
                System.out.println("✅ Верно! Ты победил босса! ✅");
                return true;
            }
            System.out.println("❌ Неправильно! Ты проиграл эту битву! ❌");
            return false;
        }

        if (difficultGame == 4 || difficultGame == 5) {
            // Квадратные уравнения
            // Генерируем целые корни
            int root1 = r.nextInt(11) - 5; // от -5 до 5
            int root2 = r.nextInt(11) - 5;

            // (x - root1)(x - root2) = x² - (root1+root2)x + (root1*root2)
            int b = -(root1 + root2);
            int c = root1 * root2;

            System.out.println("Реши квадратное уравнение: x² + (" + b + ")x + (" + c + ") = 0");
            System.out.println("⏱️ У тебя 30 секунд!");

            Scanner sc = new Scanner(System.in);
            long startTime = System.currentTimeMillis();

            Thread timerThread = new Thread(() -> {
                try {
                    for (int i = 0; i < 30; i++) {
                        Thread.sleep(1000);
                        System.out.print(".");
                    }
                } catch (InterruptedException e) {
                    // Таймер прерван
                }
            });
            timerThread.start();

            System.out.println("\nВведите первый корень:");
            int ans1 = sc.nextInt();
            System.out.println("Введите второй корень:");
            int ans2 = sc.nextInt();
            timerThread.interrupt();
            long endTime = System.currentTimeMillis();

            if ((endTime - startTime) > 30000) {
                System.out.println("\n⏰ Время вышло! Ты проиграл эту битву!");
                return false;
            }

            if ((ans1 == root1 && ans2 == root2) || (ans1 == root2 && ans2 == root1)) {
                System.out.println("✅ Верно! Ты победил босса! ✅");
                return true;
            }
            System.out.println("❌ Неправильно! Правильные корни: " + root1 + " и " + root2);
            return false;
        }

        return false;
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}