package algorithm_study.y2026.week01_linear;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * [백준 1966 - 프린터 큐]
 * https://www.acmicpc.net/problem/1966
 *
 * [문제 설명]
 * 여러분도 알다시피 여러분의 프린터 기기는 여러분이 인쇄하고자 하는 문서를
 * 인쇄 명령을 받은 순서대로, 즉 먼저 요청된 것을 먼저 인쇄한다.
 * 여러 개의 문서가 쌓인다면 Queue 자료구조에 쌓여서 FIFO - First In First Out -
 * 에 따라 인쇄가 되게 된다. 하지만 상근이는 새로운 프린터기 내부 소프트웨어를
 * 개발하였는데, 이 새로운 프린터기는 다음과 같은 조건에 따라 인쇄를 하게 된다.
 *
 * 1. 현재 Queue의 가장 앞에 있는 문서의 '중요도'를 확인한다.
 * 2. 나머지 문서들 중 현재 문서보다 중요도가 높은 문서가 하나라도 있다면,
 *    이 문서를 인쇄하지 않고 Queue의 가장 뒤에 재배치한다.
 *    그렇지 않다면 바로 인쇄를 한다.
 *
 * 예를 들어 Queue에 4개의 문서(A, B, C, D)가 있고, 중요도가 2 1 4 3 라면
 * C를 인쇄하고, 다음으로 D를 인쇄하고 A, B를 인쇄하게 된다.
 * 여러분이 할 일은, 현재 Queue에 있는 문서의 수와 중요도가 주어졌을 때,
 * 어떤 한 문서가 몇 번째로 인쇄되는지 알아내는 것이다.
 *
 * [입력 조건]
 * - 문서의 개수 N (1 <= N <= 100)
 * - 궁금한 문서가 현재 Queue에서 몇 번째에 놓여 있는지 나타내는 정수 M (0 <= M < N)
 * - N개 문서의 중요도는 1 이상 9 이하의 정수이며, 중요도가 같은 문서가 여러 개 있을 수 있다.
 *
 * [출력 조건]
 * - 각 테스트 케이스에 대해 문서가 몇 번째로 인쇄되는지 출력한다.
 */
public class Boj_01966_프린터큐 {

  /**
   * [TODO] 직접 구현해보세요!
   *
   * @param targetIndex 궁금한 문서의 초기 위치 (0-based)
   * @param priorities  각 문서의 중요도 배열 (길이 N)
   * @return targetIndex 문서가 인쇄되는 순서 (1-based)
   */
  public int solve(int targetIndex, int[] priorities) {
    Deque<int[]> queue = new ArrayDeque<>();
    for(int i=0; i < priorities.length; i++) {
      queue.addLast(new int[] {i, priorities[i]});
    }

    int printedCount = 0;
    while(!queue.isEmpty()) {
      int[] current = queue.pollFirst();
      boolean hasHigher = false;

      for(int[] e : queue) {
        if(current[1] < e[1]) {
          hasHigher = true;
          break;
        }
      }

      if(hasHigher) {
        queue.addLast(current);
      } else {
        printedCount++;
        if(current[0] == targetIndex) {
          return printedCount;
        }
      }
    }
    return 0;
  }

  // ==========================================
  // 🧪 셀프 테스트 실행기 (원본 문제 예제 기준)
  // ==========================================
  public static void main(String[] args) {
    Boj_01966_프린터큐 solver = new Boj_01966_프린터큐();

    TestCase[] testCases = {
        new TestCase(0, new int[]{5}, 1),
        new TestCase(1, new int[]{1, 2, 3, 4}, 3),
        new TestCase(5, new int[]{1, 1, 9, 1, 1, 1}, 5)
    };

    System.out.println("========== [백준 1966 - 프린터 큐 테스트] ==========");
    for (int i = 0; i < testCases.length; i++) {
      TestCase tc = testCases[i];
      int actual = solver.solve(tc.targetIndex, tc.priorities);
      boolean passed = tc.expected == actual;

      if (passed) {
        System.out.printf("  ✅ Case %d 통과 | M=%d, priorities=%s -> 결과: %d%n",
            i + 1, tc.targetIndex, Arrays.toString(tc.priorities), actual);
      } else {
        System.out.printf("  ❌ Case %d 실패 | 기대: %d, 실제: %d%n",
            i + 1, tc.expected, actual);
      }
    }
  }

  static class TestCase {
    int targetIndex;
    int[] priorities;
    int expected;

    TestCase(int targetIndex, int[] priorities, int expected) {
      this.targetIndex = targetIndex;
      this.priorities = priorities;
      this.expected = expected;
    }
  }
}
