package algorithm_study.y2026.week01_linear;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * [백준 5397 - 키로거]
 * https://www.acmicpc.net/problem/5397
 *
 * [문제 설명]
 * 창영이는 강수량의 키로거를 훔쳤다. 강수량이 비밀번호를 입력할 때,
 * 키보드에서 누른 키가 순서대로 주어진다.
 * - '<' : 커서를 왼쪽으로 이동 (가능하다면)
 * - '>' : 커서를 오른쪽으로 이동 (가능하다면)
 * - '-' : 백스페이스, 커서 바로 앞에 글자가 존재한다면 지움
 * - 그 외 문자 : 비밀번호의 일부로 입력, 커서 바로 앞에 추가
 *
 * [핵심 포인트]
 * - 테스트 케이스 여러 개와 긴 문자열 입력을 고려해 입출력 및 커서 연산 비용을 최적화하세요.
 */
public class Boj_05397_키로거 {

  /**
   * [TODO] 직접 구현해보세요!
   * 
   * @param keys 키보드 입력 문자열
   * @return 복원된 비밀번호 문자열
   */
  public String solve(String keys) {
    char[] charArr = keys.toCharArray();
    Deque<Character> leftDeque = new ArrayDeque<>();
    Deque<Character> rightDeque = new ArrayDeque<>();
    for(int i=0; i<charArr.length; i++) {
      
      switch (charArr[i]) {
        case '<': //커서 기준 < 인 경우 왼쪽 큐에서 하나를 빼 오른쪽 큐로 옮긴다
          if(!leftDeque.isEmpty()) {
            rightDeque.addFirst(leftDeque.removeLast());
          }
          break;
        case '>': //커서 기준 > 인 경우 오른쪽 큐에서 하나를 빼 왼쪽 큐로 옮긴다
          if(!rightDeque.isEmpty()) {
            leftDeque.addLast(rightDeque.removeFirst());
          }
          break;
        case '-': //커서 기준 - 인 경우 오른쪽 큐에서 하나를 제거한다. 단 가장 마지막에 위치한 문자를 제거
          if(!leftDeque.isEmpty()) {
            leftDeque.removeLast();
          }
          break;
        default:
          leftDeque.addLast(charArr[i]);
          break;
      }
    }    
    StringBuilder sb = new StringBuilder();
    for(char c : leftDeque) {
      sb.append(c);
    }
    for(char c : rightDeque) {
      sb.append(c);
    }
    return sb.toString();
  }

  // ==========================================
  // 🧪 셀프 테스트 실행기
  // ==========================================
  public static void main(String[] args) {
    Boj_05397_키로거 solver = new Boj_05397_키로거();

    TestCase[] testCases = {
        new TestCase("<<BP<A>>Cd-", "BAPC"),
        new TestCase("ThIsIsS3Cr3t", "ThIsIsS3Cr3t"),
        new TestCase("<<<---A>B--C", "C"),
        new TestCase("A<B<C>>>", "CBA")
    };

    

    System.out.println("========== [백준 5397 - 키로거 테스트] ==========");
    for (int i = 0; i < testCases.length; i++) {
      TestCase tc = testCases[i];
      String actual = solver.solve(tc.input);
      boolean passed = tc.expected.equals(actual);

      if (passed) {
        System.out.printf("  ✅ Case %d 통과 | 입력: %s -> 결과: %s%n",
            i + 1, tc.input, actual);
      } else {
        System.out.printf("  ❌ Case %d 실패 | 기대: %s, 실제: %s%n",
            i + 1, tc.expected, actual);
      }
    }
  }

  static class TestCase {
    String input;
    String expected;

    TestCase(String input, String expected) {
      this.input = input;
      this.expected = expected;
    }
  }
}
