import java.util.Scanner;

public class SkillTree {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // skill 입력
    System.out.print("선행 스킬 순서 입력: ");
    String skill = sc.nextLine();

    // skill_trees 개수 입력
    System.out.print("스킬트리 개수 입력: ");
    int n = sc.nextInt();
    sc.nextLine(); // 엔터 처리

    // skill_trees 입력
    String[] skill_trees = new String[n];
    for (int i = 0; i < n; i++) {
        System.out.print((i + 1) + "번째 스킬트리 입력: ");
        skill_trees[i] = sc.nextLine();
    }
       
    //결과출력
    SkillTree sol = new SkillTree();

    int answer  = sol.solution(skill, skill_trees);
    System.out.println("가능한 스킬트리 개수: " + answer);  // 2 출력
    }


    public int solution(String skill, String[] skill_trees) {
        int answer = 0;
        
        for (String skill_tree : skill_trees) {

            int index = 0;  // skill 문자열에서의 현재 위치
            boolean isValid = true;  // 현재 스킬 트리가 유효한지 여부

            for (char c : skill_tree.toCharArray()) {
                if (skill.indexOf(c) != -1) {  // skill 문자열에 c가 포함되어 있는 경우
                    if (c == skill.charAt(index)) {  // 현재 위치의 스킬과 일치하는 경우
                        index++;  // 다음 위치로 이동
                    } else {  // 일치하지 않는 경우
                        isValid = false;  // 유효하지 않은 스킬 트리
                        break;
                    }
                }
            }

            if (isValid) {
                answer++;  // 유효한 스킬 트리 개수 증가
            }
        }

        return answer;
    }


}