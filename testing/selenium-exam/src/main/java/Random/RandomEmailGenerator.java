
package Random;

import java.util.Random;

public class RandomEmailGenerator {
    public String randomString() {
        Random random = new Random();
        String randomString = "";

        for (int i = 0; i < 6; i++) {
            randomString += (char) (random.nextInt(26) + 'a');
        }

        return randomString + "@gmail.com";
    }
}


