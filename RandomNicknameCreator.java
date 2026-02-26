import lombok.RequiredArgsConstructor;

import java.util.Random;

@RequiredArgsConstructor
public class RandomNicknameCreator {

    private final Random random;

    private String[] firstList = {"기철초풍", "멋있는", "재미있는"};
    private String[] secondList = {"도전적인", "노란색의", "바보같은"};
    private String[] thirdList = {"돌고래", "개발자", "오랑우탄"};

    public String createRandomNickname() {

        int index1 = random.nextInt(firstList.length);
        int index2 = random.nextInt(secondList.length);
        int index3 = random.nextInt(thirdList.length);

        String result = firstList[index1] + " " + secondList[index2] + " " + thirdList[index3];

        return result;
    }

    public static void main(String[] args) {

        Random myRandom = new Random();
        RandomNicknameCreator creator = new RandomNicknameCreator(myRandom);

        String myNickname = creator.createRandomNickname();
        System.out.println("생성된 닉네임:" + myNickname);
    }
}












