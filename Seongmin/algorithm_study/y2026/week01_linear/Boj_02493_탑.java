package algorithm_study.y2026.week01_linear;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Stack;

/**
 * [백준 2493 - 탑]
 * https://www.acmicpc.net/problem/2493
 *
 * [문제 설명]
 * 일직선 위에 N개의 높이가 서로 다른 탑을 수평 직선의 오른쪽 방향으로
 * 발사되는 레이저 신호를 수신할 수 있도록 설치하였다.
 * 각 탑의 꼭대기에 레이저 송신기를 설치한 것으로 가정하고,
 * 모든 탑의 레이저 송신기는 레이저 신호를 지표면과 평행하게 수평 직선의
 * 왼쪽 방향으로 발사한다.
 *
 * 탑들의 기둥 모두에는 레이저 신호를 수신하는 장치가 설치되어 있다.
 * 한 탑에서 발사된 레이저 신호는 가장 먼저 만나는 단 하나의 탑에서만
 * 수신이 가능하다.
 *
 * 예를 들어 높이가 6, 9, 5, 7, 4인 다섯 개의 탑이 수평 직선의 일렬로
 * 서 있고, 모든 탑에서 지면과 평행한 방향의 왼쪽으로 레이저 신호를 발사한다고 하자.
 * 그러면, 높이가 4인 다섯 번째 탑에서 발사한 레이저 신호는 높이가 7인
 * 네 번째 탑이 수신을 하고, 높이가 7인 네 번째 탑의 신호는 높이가 9인
 * 두 번째 탑이, 높이가 5인 세 번째 탑의 신호도 높이가 9인 두 번째 탑이
 * 수신한다. 높이가 9인 두 번째 탑과 높이가 6인 첫 번째 탑이 보낸 레이저
 * 신호는 어떤 탑에서도 수신하지 않는다.
 *
 * 탑들의 개수 N과 탑들의 높이가 주어질 때, 각각의 탑에서 발사한 레이저 신호를
 * 어느 탑에서 수신하는지를 알아내는 프로그램을 작성하라.
 *
 * [입력 조건]
 * - 탑의 수를 나타내는 정수 N (1 <= N <= 500,000)
 * - N개의 탑들의 높이가 빈칸을 사이에 두고 순서대로 주어진다. (1 <= 높이 <= 100,000,000)
 *
 * [출력 조건]
 * - 주어진 순서대로 각각의 탑에서 발사한 레이저 신호를 수신한 탑들의
 *   번호를 하나의 빈칸을 사이에 두고 출력한다. 수신하는 탑이 없으면 0을 출력한다.
 */
public class Boj_02493_탑 {

  /**
   * [TODO] 직접 구현해보세요!
   *
   * @param heights 각 탑의 높이 배열 (길이 N)
   * @return 각 탑의 레이저를 수신한 탑의 1-based 번호 배열 (없으면 0)
   */
  public int[] solve(int[] heights) {
    //Deque<int[]> leftTowers = new ArrayDeque<>();
    List<int[]> leftTowers = new ArrayList<>();
    int[] answer = new int[heights.length];
    for(int i=0; i<heights.length; i++) {
      if(leftTowers.isEmpty()) answer[i] = 0;
      else {
        for(int k=leftTowers.size()-1; k >= 0; k--) {
          int[] leftTower = leftTowers.get(k);
          int number = leftTower[0];
          int height = leftTower[1];
          if(height >= heights[i]) {
            answer[i] = number;
            break;
          }
        }
      }
      
      leftTowers.add(new int[] {i+1, heights[i]});
    }
    return answer;
  }

  /**
   * [TODO] 직접 구현해보세요!
   *
   * @param heights 각 탑의 높이 배열 (길이 N)
   * @return 각 탑의 레이저를 수신한 탑의 1-based 번호 배열 (없으면 0)
   */
  public int[] solve2(int[] heights) {
    Deque<int[]> leftTowers = new ArrayDeque<>();
    
    int[] answer = new int[heights.length];
    for(int i=0; i<heights.length; i++) {

      while(!leftTowers.isEmpty() && leftTowers.peekLast()[1] < heights[i]) {
        leftTowers.pollLast();
      }
      answer[i] = leftTowers.isEmpty() ? 0 : leftTowers.peekLast()[0];
      leftTowers.add(new int[] {i+1, heights[i]});
    }
    return answer;
  }

  // ==========================================
  // 🧪 셀프 테스트 실행기 (원본 문제 공식 예제 기준)
  // ==========================================
  public static void main(String[] args) {
    Boj_02493_탑 solver = new Boj_02493_탑();

    TestCase[] testCases = {
        new TestCase(new int[]{6, 9, 5, 7, 4}, new int[]{0, 0, 2, 2, 4})
    };

    System.out.println("========== [백준 2493 - 탑 테스트] ==========");
    for (int i = 0; i < testCases.length; i++) {
      TestCase tc = testCases[i];
      int[] actual = solver.solve2(tc.heights);
      boolean passed = Arrays.equals(tc.expected, actual);

      if (passed) {
        System.out.printf("  ✅ Case %d 통과 | 결과: %s%n",
            i + 1, Arrays.toString(actual));
      } else {
        System.out.printf("  ❌ Case %d 실패 | 기대: %s, 실제: %s%n",
            i + 1, Arrays.toString(tc.expected), Arrays.toString(actual));
      }
    }
  }

  static class TestCase {
    int[] heights;
    int[] expected;

    TestCase(int[] heights, int[] expected) {
      this.heights = heights;
      this.expected = expected;
    }
  }
}
