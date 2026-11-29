package algorithm_study.common;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Test<T, R> {

  //테스트 케이스
  public record TestCase<T, R>(T input, R expected) {}

  //테스트 케이스 목록
  private final List<TestCase<T, R>> testCases = new ArrayList<>();

  //테스트 결과
  private int passedCount;
  private int failedCount;


  /**
   * 테스트 케이스 등록
   * @param <T> 입력 타입
   * @param <R> 예상 결과 타입
   * @param input 입력 인자 값
   * @param expected 예상 결과 값
   */
  public void addTestCase(T input, R expected) {
    testCases.add(new TestCase<>(input, expected));
  }

  public void runTest(String solutionName, SolutionInterface<T, R> solution) {
    
    
    passedCount = 0;
    failedCount = 0;
    
    long totalStart = System.nanoTime();
    System.out.println();
    System.out.println("========== [" + solutionName + "]");


    for (int i = 0; i < testCases.size(); i++) {
      try {
        TestCase<T, R> tc = testCases.get(i);

        long start = System.nanoTime();
        R actual = solution.solve(tc.input());
        long elapsed = System.nanoTime() - start;
        boolean passed = Objects.equals(actual, tc.expected());

        if (passed) {
          passedCount++;
          System.out.printf(
              "✅ Case %d 통과 | 입력: %s | 기대: %s | 실제: %s | %.3f ms%n",
              i + 1, tc.input(), tc.expected(), actual, elapsed / 1_000_000.0);
        } else {
          failedCount++;
          System.out.printf(
              "❌ Case %d 실패 | 입력: %s | 기대: %s | 실제: %s | %.3f ms%n\"",
              i + 1, tc.input(), tc.expected(), actual, elapsed / 1_000_000.0);
        }

      } catch (Exception e) {
        System.out.printf(
            "⚠️ Case %d 에러: %s%n",
            i + 1, e.getMessage());
      }
    }
    long totalElapsed = System.nanoTime() - totalStart;

    printSummary(totalElapsed);
  }

  /**
   * 테스트 결과 출력
   */
  private void printSummary(long totalElapsed) {
    int totalCount = testCases.size();
    System.out.println("------------------------------------");
    System.out.printf(
            "전체: %d | 성공: %d | 실패: %d%n",
            totalCount,
            passedCount,
            failedCount
    );

    System.out.printf(
            "총 실행 시간: %.3f ms%n",
            totalElapsed / 1_000_000.0
    );

    System.out.println("------------------------------------");

  }

  /**
   * 테스트 케이스 초기화
   */
  public void clearTestCases() {
    testCases.clear();
    passedCount = 0;
    failedCount = 0;
  }

  /**
   * 테스트 케이스 개수
   */
  public int getTestCaseCount() {
    return testCases.size();
  }
}
