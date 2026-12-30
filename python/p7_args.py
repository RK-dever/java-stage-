def check(choice):
    if choice == 1:
        return "你好"
    return "输入的代码有误"

while True:
    choice = int(input("1 说句话 / 0 退出："))
    if choice == 0 :
        break
    print(check(choice))