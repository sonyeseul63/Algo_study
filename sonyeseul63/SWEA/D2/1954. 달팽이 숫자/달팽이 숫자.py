# 기본 제공코드는 임의 수정해도 관계 없습니다. 단, 입출력 포맷 주의
# 아래 표준 입출력 예제 필요시 참고하세요.

# 표준 입력 예제
'''
a = int(input())                        정수형 변수 1개 입력 받는 예제
b, c = map(int, input().split())        정수형 변수 2개 입력 받는 예제 
d = float(input())                      실수형 변수 1개 입력 받는 예제
e, f, g = map(float, input().split())   실수형 변수 3개 입력 받는 예제
h = input()                             문자열 변수 1개 입력 받는 예제
'''

# 표준 출력 예제
'''
a, b = 6, 3
c, d, e = 1.0, 2.5, 3.4
f = "ABC"
print(a)                                정수형 변수 1개 출력하는 예제
print(b, end = " ")                     줄바꿈 하지 않고 정수형 변수와 공백을 출력하는 예제
print(c, d, e)                          실수형 변수 3개 출력하는 예제
print(f)                                문자열 1개 출력하는 예제
'''




'''
아래의 구문은 input.txt 를 read only 형식으로 연 후,
앞으로 표준 입력(키보드) 대신 input.txt 파일로부터 읽어오겠다는 의미의 코드입니다.
여러분이 작성한 코드를 테스트 할 때, 편의를 위해서 input.txt에 입력을 저장한 후,
아래 구문을 이용하면 이후 입력을 수행할 때 표준 입력 대신 파일로부터 입력을 받아올 수 있습니다.
따라서 테스트를 수행할 때에는 아래 주석을 지우고 이 구문을 사용하셔도 좋습니다.
아래 구문을 사용하기 위해서는 import sys가 필요합니다.
단, 채점을 위해 코드를 제출하실 때에는 반드시 아래 구문을 지우거나 주석 처리 하셔야 합니다.
'''
#import sys
#sys.stdin = open("input.txt", "r")

T = int(input())
for test_case in range(1, T+1):
    n = int(input())
    board = [[0] * n for _ in range(n)]
    
    # 좌표 이동(우, 하, 좌, 상)
    dr = [0, 1, 0, -1]
    dc = [1, 0, -1, 0]

    # 달팽이 숫자 만들기 (방향 전환의 트리거? 0이 아니거나 범위 오버)
    cr, cc= 0, 0
    i = 0 #i는 방향
    for now in range(1, (n*n)+1):
        # 현재 값 넣기
        board[cr][cc] = now
        # 같은 방향에서의 다음 자리
        nr = cr + dr[i]
        nc = cc + dc[i]
        # 유효성 검사
        if nr<0 or nr>=n or nc<0 or nc>=n or board[nr][nc] != 0:
            # 방향(i) 바꾸고 다음 자리
            i = (i + 1) % 4
            nr = cr + dr[i]
            nc = cc + dc[i]
        # 다음 자리를 현재로
        cr = nr
        cc = nc

    # 출력
    print(f"#{test_case}")
    for i in range(n):
        print(*board[i])
