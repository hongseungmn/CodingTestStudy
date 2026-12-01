package algorithm_study.y2026.week01_linear;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

/**
 * [백준 10799 - 쇠막대기]
 * https://www.acmicpc.net/problem/10799
 *
 * [문제 설명]
 * 여러 개의 쇠막대기를 레이저로 절단하려고 한다. 효율적인 작업을 위해서
 * 쇠막대기를 아래에서 위로 겹쳐 놓고, 레이저를 위에서 수직으로 발사하여
 * 쇠막대기를 자른다. 쇠막대기와 레이저의 배치는 다음 조건을 만족한다.
 *
 * - 쇠막대기는 자신보다 긴 쇠막대기 위에만 놓일 수 있다. - 쇠막대기를 다른 쇠막대기
 *   위에 놓는 경우 완전히 포함되도록 놓되, 끝점은 겹치지 않도록 놓는다.
 * - 각 쇠막대기를 자르는 레이저는 적어도 하나 존재한다.
 * - 레이저는 어떤 쇠막대기의 양 끝점과도 겹치지 않는다.
 *
 * 위 조건의 배치와 레이저는 괄호 문자로 표현된다.
 * 1. 레이저는 여는 괄호와 닫는 괄호의 인접한 쌍 '()'으로 표현된다.
 *    또한, 모든 '()'는 반드시 레이저를 표현한다.
 * 2. 쇠막대기의 왼쪽 끝은 여는 괄호 '(', 오른쪽 끝은 닫힌 괄호 ')'로 표현된다.
 *
 * 잘려진 쇠막대기 조각의 총 개수를 구하는 프로그램을 작성하시오.
 *
 * [입력 조건]
 * - 한 줄에 괄호 문자가 공백 없이 순서대로 주어진다.
 * - 괄호 문자의 개수는 최대 100,000이다.
 *
 * [출력 조건]
 * - 잘려진 조각의 총 개수를 나타내는 정수를 한 줄에 출력한다.
 */
public class Boj_10799_쇠막대기 {

  /**
   * [TODO] 직접 구현해보세요!
   *
   * @param arrangement 쇠막대기와 레이저를 나타내는 괄호 문자열
   * @return 잘려진 쇠막대기 조각의 총 개수
   */
  public int solve(String arrangement) {
    char[] arr = arrangement.toCharArray();
    int answer = 0;
    Stack<Character> stack = new Stack<>();
    
    for(int i=0; i<arr.length; i++) {
      if(arr[i] == '(') {
        // 레이저인지 판단
        if(arr[i+1] == ')') {// 레이저
          answer += stack.size();
          i++;
        } else {
          stack.add(arr[i]);
        }
      } else {
        if(!stack.isEmpty()) {
          stack.pop();
          answer++;
        }
      }
      
    }
    return answer;
  }

  // ==========================================
  // 🧪 셀프 테스트 실행기 (원본 문제 공식 예제 기준)
  // ==========================================
  public static void main(String[] args) {
    Boj_10799_쇠막대기 solver = new Boj_10799_쇠막대기();

    TestCase[] testCases = {
        new TestCase("()(((()())(())()))(())", 17),
        new TestCase("(((()(()()))(())()))(()())()", 24)
    };

    System.out.println("========== [백준 10799 - 쇠막대기 테스트] ==========");
    for (int i = 0; i < testCases.length; i++) {
      TestCase tc = testCases[i];
      int actual = solver.solve(tc.arrangement);
      boolean passed = tc.expected == actual;

      if (passed) {
        System.out.printf("  ✅ Case %d 통과 | 결과: %d%n", i + 1, actual);
      } else {
        System.out.printf("  ❌ Case %d 실패 | 기대: %d, 실제: %d%n",
            i + 1, tc.expected, actual);
      }
    }
  }

  static class TestCase {
    String arrangement;
    int expected;

    TestCase(String arrangement, int expected) {
      this.arrangement = arrangement;
      this.expected = expected;
    }
  }
}
