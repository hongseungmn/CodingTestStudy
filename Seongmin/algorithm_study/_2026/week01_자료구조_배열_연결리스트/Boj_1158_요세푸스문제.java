package algorithm_study._2026.week01_자료구조_배열_연결리스트;

import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * [백준 1158 - 요세푸스 문제] (Silver 4)
 * https://www.acmicpc.net/problem/1158
 * 
 * [문제 설명]
 * 1번부터 N번까지 N명의 사람이 원을 이루면서 앉아있고, 양의 정수 K(<= N)가 주어진다.
 * 순서대로 K번째 사람을 제거한다. 한 사람이 제거되면 남은 사람들로 이루어진 원을 따라 이 과정을 계속해 나간다.
 * N명의 사람이 모두 제거될 때까지 계속된다. 제거되는 순서를 (N, K)-요세푸스 순열이라고 한다.
 * 
 * [예시]
 * N = 7, K = 3 -> <3, 6, 2, 7, 5, 1, 4>
 */
@FunctionalInterface
interface SolutionInterface {
  List<Integer> solve(int n, int k);
}

public class Boj_1158_요세푸스문제 {

  /**
   * ArrayList + 모듈러 인덱스 풀이
   * 
   * @param n 사람의 수 (1 <= N <= 5,000)
   * @param k 제거할 순번 (1 <= K <= N)
   * @return 제거되는 순서 리스트
   */
  public static List<Integer> solution1(int n, int k) {
    // List 생성
    List<Integer> circle = new ArrayList<>();
    List<Integer> answer = new ArrayList<>();

    for (int i = 1; i <= n; i++) {
      circle.add(i);
    }

    int removeIndex = k - 1;
    while (!circle.isEmpty()) {

      // 1. 현재 유효한 인덱스 범위(0 ~ circle.size() - 1)로 맞추기
      int remove = circle.remove(removeIndex);
      answer.add(remove);

      // 2. 원소가 남아 있다면 다음 제거 인덱스를 원형(나머지 연산)으로 계산하기
      if (!circle.isEmpty()) {
        removeIndex = (removeIndex + k - 1) % circle.size();/* 여기에 k-1 이동과 % circle.size() 적용 */
      }
    }

    return answer;
  }

  /**
   * [Queue / ArrayDeque]를 이용한 회전 풀이
   * [원리]
   * - 1부터 N까지 큐에 넣음
   * - K-1번 앞의 사람을 꺼내서(poll) 뒤로 다시 집어넣음(offer) -> 원형 회전
   * - 큐가 빌 때까지 반복
   * 
   * @param n 사람의 수 (1 <= N <= 5,000)
   * @param k 제거할 순번 (1 <= K <= N)
   * @return 제거되는 순서 리스트
   */
  public static List<Integer> solution2(int n, int k) {
    // List 생성
    List<Integer> answer = new ArrayList<>();
    Queue<Integer> queue = new ArrayDeque<>();

    for(int i=1; i<=n; i++) {
      queue.offer(i);
    }

    while(!queue.isEmpty()) {
      //1. K-1번 앞에서 꺼내서 뒤로 회전
      for(int i=0; i < k - 1; i++) {
        queue.offer(queue.poll());
      }
      //2. K번째 사람 제거
      answer.add(queue.poll());
    }
    return answer;
  }

  // ==========================================
  // 🧪 자체 테스트 실행기
  // ==========================================
  public static void main(String[] args) {
    System.out.println("********** [백준 1158 - 요세푸스 문제 테스트] ");
    System.out.println();

    // Set up TestCase
    TestCase[] testCases = {
        new TestCase(7, 3, List.of(3, 6, 2, 7, 5, 1, 4)),
        new TestCase(1, 1, List.of(1)),
        new TestCase(5, 2, List.of(2, 4, 1, 5, 3))
    };

    // Run Test
    runTest("방법 1: ArrayList + 모듈러 인덱스 풀이", testCases, Boj_1158_요세푸스문제::solution1);
    System.out.println();
    runTest("방법 2: Queue / ArrayDeque를 이용한 회전 풀이", testCases, Boj_1158_요세푸스문제::solution2);
    System.out.println();
  }

  public static void runTest(String solutionName, TestCase[] testCases, SolutionInterface solution) {
    System.out.println("========== [" + solutionName + "] ");
    for (int i = 0; i < testCases.length; i++) {
      try {
        TestCase tc = testCases[i];
        List<Integer> actual = solution.solve(tc.n, tc.k);
        boolean passed = actual.equals(tc.expected);

        if (passed) {
          System.out.printf("  ✅ Case %d 통과 | N=%d, K=%d -> 결과: %s%n",
              i + 1, tc.n, tc.k, actual);
        } else {
          System.out.printf("  ❌ Case %d 실패 | 기대: %s, 실제: %s%n",
              i + 1, tc.expected, actual);
        }
      } catch (Exception e) {
        System.out.printf("  ⚠️  Case %d 실패 에러 발생 : %s%n",
            i + 1, e.getMessage());
      }
    }
  }

  static class TestCase {
    int n;
    int k;
    List<Integer> expected;

    TestCase(int n, int k, List<Integer> expected) {
      this.n = n;
      this.k = k;
      this.expected = expected;
    }
  }
}
