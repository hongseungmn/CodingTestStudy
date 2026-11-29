package algorithm_study.y2026.week01_linear;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import java.util.function.BiFunction;

/**
 * [백준 1406 - 에디터] (Silver 2)
 * https://www.acmicpc.net/problem/1406
 *
 * [문제 설명]
 * 간단한 텍스트 에디터를 구현하려고 한다. 커서는 문장의 맨 앞, 맨 뒤, 또는 중간에 위치할 수 있다.
 * 명령어:
 *   - L: 커서를 왼쪽으로 한 칸 옮김 (맨 앞이면 무시)
 *   - D: 커서를 오른쪽으로 한 칸 옮김 (맨 뒤면 무시)
 *   - B: 커서 왼쪽의 문자를 삭제 (맨 앞이면 무시)
 *   - P $: 문자 $를 커서 왼쪽에 추가
 *
 * [제한사항]
 *   - 문자열 길이 N, 명령어 개수 M <= 500,000
 *
 * [풀이 비교]
 *   - solution1: StringBuilder + 커서 인덱스
 *       insert(i, c) / deleteCharAt(i) → 내부적으로 O(N) 배열 이동
 *       전체: O(N * M) → 시간 초과 위험!
 *
 *   - solution2: Two Stacks (커서 왼쪽 / 오른쪽 두 스택으로 분리)
 *       L/D/B/P 모두 O(1)
 *       전체: O(N + M) → 시간 초과 없음 ✅
 */
public class Boj_1406_에디터 {

    // ==========================================
    // 📦 이 문제 전용 TestCase inner class
    // (initial, commands, expected 세 필드가 필요해서 별도 정의)
    // ==========================================
    static class TestCase {
        final String initial;
        final String[] commands;
        final String expected;

        TestCase(String initial, String[] commands, String expected) {
            this.initial = initial;
            this.commands = commands;
            this.expected = expected;
        }
    }

    // ==========================================
    // 풀이 1: StringBuilder + 커서 인덱스
    // 시간복잡도: O(N * M) — 삽입/삭제 시 O(N) 이동 발생
    // ==========================================
    public static String solution1(String initial, String[] commands) {
        int pointer = initial.length(); // 커서: 초기에는 맨 뒤
        StringBuilder sb = new StringBuilder(initial);
        for (String command : commands) {
            switch (command.charAt(0)) {
                case 'L':
                    if (pointer > 0) pointer--;
                    break;
                case 'D':
                    if (pointer < sb.length()) pointer++;
                    break;
                case 'B':
                    if (pointer > 0) {
                        sb.deleteCharAt(pointer - 1);
                        pointer--;
                    }
                    break;

                case 'P':
                    char c = command.charAt(2);
                    sb.insert(pointer, c);
                    pointer++;
                    break;
            }
        }

        return sb.toString();
    }

    // ==========================================
    // 풀이 2: Two Stacks
    //
    // 핵심 아이디어:
    //   left  스택: 커서 왼쪽 문자들 (top = 커서 바로 왼쪽)
    //   right 스택: 커서 오른쪽 문자들 (top = 커서 바로 오른쪽)
    //
    //   L  → left에서 꺼내 right에 넣기 (커서가 왼쪽으로 이동)
    //   D  → right에서 꺼내 left에 넣기 (커서가 오른쪽으로 이동)
    //   B  → left에서 꺼내서 버리기 (커서 왼쪽 삭제)
    //   P x→ left에 x 넣기 (커서 왼쪽에 삽입, 커서는 x 오른쪽으로)
    //
    // 시간복잡도: O(N + M) — 모든 연산 O(1)
    // ==========================================
    public static String solution2(String initial, String[] commands) {
        // ArrayDeque를 스택처럼 쓸 때: push(=addFirst), pop(=removeFirst), isEmpty()
        Deque<Character> left  = new ArrayDeque<>();
        Deque<Character> right = new ArrayDeque<>();

        // initial 문자열을 left 스택에 넣기
        // → 커서가 맨 뒤에 있으므로 left에 순서대로(top이 마지막 글자가 되도록) 쌓아야 함
        // push()는 addFirst()이므로: 앞글자부터 push하면 top이 앞글자 → 역순
        // 따라서 addLast()로 쌓아야 top(=pollLast)이 마지막 글자
        for (char ch : initial.toCharArray()) {
            left.addLast(ch); // bottom: 첫 글자, top(Last): 마지막 글자
        }

        for (String command : commands) {
            switch (command.charAt(0)) {
                case 'L':
                    if (!left.isEmpty()) {
                        right.addLast(left.pollLast()); // left top → right top
                    }
                    break;
                case 'D':
                    if (!right.isEmpty()) {
                        left.addLast(right.pollLast()); // right top → left top
                    }
                    break;
                case 'B':
                    if (!left.isEmpty()) {
                        left.pollLast(); // 커서 왼쪽 삭제
                    }
                    break;
                case 'P':
                    char c = command.charAt(2);
                    left.addLast(c); // 커서 왼쪽에 삽입
                    break;
            }
        }

        // 결과 조립: left 순서 그대로 + right 역순(top부터)
        StringBuilder sb = new StringBuilder();
        for (char ch : left) {   // ArrayDeque iteration: first → last (즉, bottom → top)
            sb.append(ch);
        }
        // right는 bottom → last 순서이지만, 화면에서는 커서 바로 오른쪽(top=last)부터 써야 함
        // → right를 역순으로 append
        // right.addLast()로 쌓았으므로 iterator는 first→last = 커서에서 먼 쪽 → 가까운 쪽
        // descendingIterator()를 쓰면 last→first = 커서 바로 오른쪽 → 먼 쪽 순
        java.util.Iterator<Character> it = right.descendingIterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }

        return sb.toString();
    }

    // ==========================================
    // ⏱️ 벤치마크: 시간 초과 시뮬레이션
    // N=100,000 초기문자열, M=500,000 명령어로 측정
    // ==========================================
    static void runBenchmark(BiFunction<String, String[], String> sol, String name, int n, int m) {
        Random rand = new Random(42);

        // 초기 문자열 생성 (소문자 알파벳 n개)
        StringBuilder initSb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            initSb.append((char) ('a' + rand.nextInt(26)));
        }
        String initial = initSb.toString();

        // 명령어 생성 (L/D/B/P 중 랜덤, P는 소문자 알파벳 하나 붙임)
        String[] commands = new String[m];
        char[] ops = {'L', 'D', 'B', 'P'};
        for (int i = 0; i < m; i++) {
            char op = ops[rand.nextInt(4)];
            if (op == 'P') {
                commands[i] = "P " + (char) ('a' + rand.nextInt(26));
            } else {
                commands[i] = String.valueOf(op);
            }
        }

        // 측정
        long start = System.currentTimeMillis();
        sol.apply(initial, commands);
        long elapsed = System.currentTimeMillis() - start;

        System.out.printf("  ⏱  %-12s | N=%,d, M=%,d | %,d ms%n", name, n, m, elapsed);
    }

    // ==========================================
    // 🧪 메인: 테스트 + 벤치마크
    // ==========================================
    public static void main(String[] args) {
        System.out.println("========== [백준 1406 - 에디터] ==========\n");

        // --- 정확성 테스트 ---
        TestCase[] testCases = {
            new TestCase("abcd", new String[]{"P x", "L", "P y"}, "abcdyx"),
            new TestCase("abc",  new String[]{"L","L","L","L","L","P x"}, "xabc"),
            new TestCase("dmih", new String[]{"B","B","P x","L","B","B","B","P y","D","D","P z"}, "yxz"),
        };

        System.out.println("[solution1 - StringBuilder]");
        boolean s1ok = true;
        for (int i = 0; i < testCases.length; i++) {
            TestCase tc = testCases[i];
            String actual = solution1(tc.initial, tc.commands);
            boolean passed = actual.equals(tc.expected);
            s1ok &= passed;
            System.out.printf("  %s Case %d | 초기: \"%s\" → 결과: \"%s\"%s%n",
                passed ? "✅" : "❌", i + 1, tc.initial, actual,
                passed ? "" : "  (기대: \"" + tc.expected + "\")");
        }

        System.out.println("\n[solution2 - Two Stacks]");
        boolean s2ok = true;
        for (int i = 0; i < testCases.length; i++) {
            TestCase tc = testCases[i];
            String actual = solution2(tc.initial, tc.commands);
            boolean passed = actual.equals(tc.expected);
            s2ok &= passed;
            System.out.printf("  %s Case %d | 초기: \"%s\" → 결과: \"%s\"%s%n",
                passed ? "✅" : "❌", i + 1, tc.initial, actual,
                passed ? "" : "  (기대: \"" + tc.expected + "\")");
        }

        // --- 벤치마크 (두 풀이가 모두 정확해야 의미 있음) ---
        if (s1ok && s2ok) {
            System.out.println("\n[⏱  시간 초과 시뮬레이션]");
            System.out.println("  (N=100,000 초기문자열, M=500,000 명령어 — 백준 최대 제한)");
            runBenchmark(Boj_1406_에디터::solution1, "solution1", 100_000, 500_000);
            runBenchmark(Boj_1406_에디터::solution2, "solution2", 100_000, 500_000);
            System.out.println();
            System.out.println("  💡 백준 시간 제한: 0.3초 (300ms)");
            System.out.println("     solution1이 300ms 초과 → 실제 채점에서 시간 초과 (TLE)");
            System.out.println("     solution2는 O(N+M)으로 안정적으로 통과!");
        } else {
            System.out.println("\n  ⚠️  정확성 테스트 실패 — 벤치마크는 생략합니다.");
        }
    }
}
