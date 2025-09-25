import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class FairNonRepeatingWheel {

    private final List<String> options = Arrays.asList(
            "Александр", "Александра", "Миша", "Юра",
            "Андрей", "Роман", "Женя", "Илья"
    );
    private String lastResult = null;
    private final Random random = new Random();

    public String spin() {
        List<String> selectableOptions = new ArrayList<>(options);

        if (lastResult != null) {
            selectableOptions.remove(lastResult);
        }

        int randomIndex = random.nextInt(selectableOptions.size());
        String currentResult = selectableOptions.get(randomIndex);

        lastResult = currentResult;
        return currentResult;
    }

    public static void main(String[] args) {
        FairNonRepeatingWheel wheel = new FairNonRepeatingWheel();

        String winner = wheel.spin();
        System.out.println("Победитель: " + winner);
    }
}