스킬트리(Skill Tree) 문제 풀이 - Java
# 설명
[핵심 로직] 세 함수가 함께 동작하는 흐름
선행 스킬 순서가 skill = "CBD"이고, 검사할 스킬트리가 tree = "BACDE"일 때의 동작 과정입니다.

toCharArray(): 문자열을 ['B', 'A', 'C', 'D', 'E'] 배열로 변환하여 한 글자씩 확인합니다.

indexOf(c): 현재 글자가 선행 스킬(skill)에 포함된 스킬인지 확인합니다.

포함되지 않으면(-1) -> 순서와 상관없으므로 패스.

포함되면 아래 순서 확인 단계로 이동.

charAt(index): 포함된 스킬이라면, 지금 배울 차례인 skill.charAt(index)와 일치하는지 비교합니다.

일치하면 -> index++ (다음 스킬 준비).

일치하지 않으면 -> isValid = false (잘못된 순서, 즉시 중단).

[단계별 확인 프로세스]
단계	체크 항목	결과 처리
1단계	skill에 포함된 글자인가?	포함 X: 무시하고 다음 글자로 이동
2단계	지금 배울 차례의 스킬이 맞는가?	
일치: index 증가


불일치: 유효하지 않은 스킬트리 (break)

[사용된 주요 내장 함수]
indexOf(char c): 문자열에서 해당 문자의 위치를 반환 (없으면 -1).

charAt(int i): 문자열의 i번째 위치에 있는 문자를 반환.

toCharArray(): 문자열을 문자(char) 배열로 변환.

# 시행착오 / 어려운 점
[발상의 전환]
처음에는 스킬트리에 포함된 단어들을 미리 다 찾아내고 나중에 순서를 맞추려니 로직이 꼬였습니다. 하지만 스킬트리를 처음부터 한 글자씩 읽으면서, 선행 스킬에 해당하는 글자가 나올 때마다 현재 배울 순번(index)과 즉시 대조하는 방식을 적용하여 코드를 훨씬 직관적이고 간단하게 구현할 수 있었습니다.

# 코드 구현 (Java)
Java
class Solution {
    public int solution(String skill, String[] skill_trees) {
        int answer = 0;
        
        for (String skill_tree : skill_trees) {
            int index = 0; // skill에서 현재 배워야 할 순서 (0: C, 1: B, 2: D)
            boolean isValid = true;

            for (char c : skill_tree.toCharArray()) {
                // 1. 현재 스킬이 선행 스킬 목록에 있는지 확인
                if (skill.indexOf(c) != -1) {
                    // 2. 있다면, 현재 배울 차례인 스킬과 일치하는지 확인
                    if (c == skill.charAt(index)) {
                        index++; // 맞으면 다음 순서로
                    } else {
                        isValid = false; // 틀리면 탈락
                        break;
                    }
                }
            }

            if (isValid) {
                answer++;
            }
        }
        
        return answer;
    }
}