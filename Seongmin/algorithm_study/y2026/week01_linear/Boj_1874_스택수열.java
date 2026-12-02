package algorithm_study.y2026.week01_linear;

import java.util.Objects;

/**
 * [백준 1874 - 스택 수열] (Silver 2)
 * https://www.acmicpc.net/problem/1874
 *
 * [문제 설명]
 * 1부터 N까지의 수를 스택에 넣었다가 뽑아 늘어놓음으로써, 하나의 수열을 만들 수 있다.
 * 스택에 push하는 순서는 반드시 오름차순을 지키도록 한다.
 * 임의의 수열이 주어졌을 때 스택을 이용해 그 수열을 만들 수 있는지 없는지,
 * 있다면 어떤 순서로 push(+)와 pop(-) 연산을 수행해야 하는지 구하는 프로그램을 작성하시오.
 *
 * [제한사항]
 * - 1 <= N <= 100,000
 * - 수열을 이루는 정수는 1 이상 N 이하이며, 같은 정수가 두 번 나오는 일은 없다.
 * - 수열을 만들 수 있으면 '+'와 '-' 연산을 한 줄에 한 개씩 담은 문자열을 반환하고,
 *   만들 수 없으면 "NO"를 반환한다.
 */
public class Boj_1874_스택수열 {

    /**
     * [TODO] 직접 구현해보세요!
     * @param n 수열의 길이 (1부터 N까지의 정수 사용)
     * @param target 만들어야 하는 목표 수열 (길이 N)
     * @return 가능한 경우 '+'와 '-'를 '\n'으로 구분한 문자열, 불가능한 경우 "NO"
     */
    public static String solve(int n, int[] target) {
        // TODO: 여기에 코드를 작성하세요.
        return "";
    }

    // ==========================================
    // 🧪 셀프 테스트 실행기
    // ==========================================
    public static void main(String[] args) {
        System.out.println("========== [백준 1874 - 스택 수열 테스트] ==========");

        TestCase[] testCases = {
            new TestCase(
                8,
                new int[]{4, 3, 6, 8, 7, 5, 2, 1},
                "+\n+\n+\n+\n-\n-\n+\n+\n-\n-\n+\n-\n-\n-\n-\n-"
            ),
            new TestCase(
                5,
                new int[]{1, 2, 5, 3, 4},
                "NO"
            )
        };

        for (int i = 0; i < testCases.length; i++) {
            TestCase tc = testCases[i];
            String actual = solve(tc.n, tc.target);
            boolean passed = Objects.equals(actual, tc.expected);

            if (passed) {
                System.out.printf("  ✅ Case %d 통과%n", i + 1);
            } else {
                System.out.printf("  ❌ Case %d 실패%n[기대]%n%s%n[실제]%n%s%n",
                        i + 1, tc.expected, actual);
            }
        }
    }

    static class TestCase {
        int n;
        int[] target;
        String expected;

        TestCase(int n, int[] target, String expected) {
            this.n = n;
            this.target = target;
            this.expected = expected;
        }
    }
}
